from __future__ import annotations
from dataclasses import dataclass
from typing import Dict, List, Tuple, Iterable, Optional
import csv

# Optional ML layer
try:
    from sklearn.linear_model import LogisticRegression
    _HAS_SK = True
except Exception:
    _HAS_SK = False


TRAITS = ["O", "C", "E", "A", "N"]  # Openness, Conscientiousness, Extraversion, Agreeableness, Neuroticism


# ------------------ User ------------------
@dataclass(frozen=True)
class User:
    id: str
    traits: Dict[str, float]  # Each in [0,1]; keys: O,C,E,A,N

    def vector(self) -> List[float]:
        return [float(self.traits[t]) for t in TRAITS]


def clamp01(x: float) -> float:
    return max(0.0, min(1.0, x))


# ------------------ Matcher ------------------
class KnowledgeBasedMatcher:
    def __init__(self, weights: Optional[Dict[str, float]] = None):
        self.weights = weights or {"O": 0.8, "C": 1.2, "E": 0.9, "A": 1.4, "N": 1.4}
        self._ml: Optional[LogisticRegression] = None

    def base_similarity(self, u: User, v: User) -> Tuple[float, Dict[str, float]]:
        sims = {}
        num, den = 0.0, 0.0
        for t in TRAITS:
            diff = abs(u.traits[t] - v.traits[t])
            sim = 1.0 - diff
            sims[t] = sim
            w = self.weights[t]
            num += w * sim
            den += w
        return (num / den if den else 0.0), sims

    def rule_adjustments(self, u: User, v: User, sims: Dict[str, float]) -> Tuple[float, List[str]]:
        reasons = []
        delta = 0.0
        if u.traits["A"] > 0.7 and v.traits["A"] > 0.7:
            delta += 0.06
            reasons.append("Both high in Agreeableness → kinder conflict resolution (+)")
        if u.traits["N"] > 0.7 and v.traits["N"] > 0.7:
            delta -= 0.10
            reasons.append("Both high in Neuroticism → elevated stress (–)")
        if max(u.traits["C"], v.traits["C"]) > 0.75:
            delta += 0.04
            reasons.append("At least one highly Conscientious → reliability (+)")
        if abs(u.traits["C"] - v.traits["C"]) > 0.5:
            delta -= 0.06
            reasons.append("Big Conscientiousness gap → clashing habits (–)")
        if u.traits["O"] > 0.65 and v.traits["O"] > 0.65 and sims["O"] > 0.6:
            delta += 0.03
            reasons.append("Shared high Openness → curiosity/values fit (+)")
        diff_E = abs(u.traits["E"] - v.traits["E"])
        if 0.2 <= diff_E <= 0.4:
            delta += 0.02
            reasons.append("Mild Extraversion difference → healthy social balance (+)")
        elif diff_E > 0.6:
            delta -= 0.03
            reasons.append("Large Extraversion gap → lifestyle friction (–)")
        delta = max(-0.2, min(0.2, delta))
        return delta, reasons

    def raw_score(self, u: User, v: User) -> Tuple[float, List[str]]:
        base, sims = self.base_similarity(u, v)
        delta, reasons = self.rule_adjustments(u, v, sims)
        score = clamp01(base + delta)
        explanations = [f"Base similarity={base:.2f}"]
        key_tr = sorted(TRAITS, key=lambda t: self.weights[t] * sims[t], reverse=True)[:2]
        for t in key_tr:
            explanations.append(f"Strong similarity on {t} (sim={sims[t]:.2f})")
        explanations.extend(reasons)
        return score, explanations

    def rank_partners(self, target: User, candidates: Iterable[User], top_k: int = 5) -> List[Tuple[User, float, List[str]]]:
        scored = []
        for c in candidates:
            if c.id == target.id:
                continue
            s, expl = self.raw_score(target, c)
            scored.append((c, s, expl))
        scored.sort(key=lambda t: t[1], reverse=True)
        return scored[:top_k]

    def _pair_features(self, u: User, v: User) -> List[float]:
        sims = [1.0 - abs(u.traits[t] - v.traits[t]) for t in TRAITS]
        diffs = [abs(u.traits[t] - v.traits[t]) for t in TRAITS]
        kb_score, _ = self.raw_score(u, v)
        return sims + diffs + [kb_score]

    def fit_ml(self, labeled_pairs: List[Tuple[User, User, int]]):
        if not _HAS_SK:
            raise RuntimeError("scikit-learn not available.")
        X, y = [], []
        for a, b, lab in labeled_pairs:
            X.append(self._pair_features(a, b))
            y.append(int(lab))
        model = LogisticRegression(max_iter=200)
        model.fit(X, y)
        self._ml = model
        return model

    def predict_proba(self, u: User, v: User) -> float:
        if self._ml is None:
            s, _ = self.raw_score(u, v)
            return s
        x = [self._pair_features(u, v)]
        return float(self._ml.predict_proba(x)[0, 1])


# ------------------ CSV Pipeline ------------------
def load_users_from_csv(path: str) -> List[User]:
    users = []
    with open(path, "r", newline="") as f:
        reader = csv.DictReader(f)
        for row in reader:
            traits = {t: float(row[t]) for t in TRAITS}
            users.append(User(row["id"], traits))
    return users


def write_rankings_to_csv(path: str, users: List[User], matcher: KnowledgeBasedMatcher, top_k: int = 3):
    with open(path, "w", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["user", "partner", "match_percent", "reasons"])
        for u in users:
            ranked = matcher.rank_partners(u, users, top_k=top_k)
            for partner, score, reasons in ranked:
                percent = round(score * 100, 1)
                writer.writerow([u.id, partner.id, f"{percent}%", " | ".join(reasons[:3])])


# ------------------ Main ------------------
if __name__ == "__main__":
    users = load_users_from_csv("users.csv")
    matcher = KnowledgeBasedMatcher()
    write_rankings_to_csv("ranked_matches.csv", users, matcher, top_k=3)
    print("✅ Ranked matches with percentages written to ranked_matches.csv")
