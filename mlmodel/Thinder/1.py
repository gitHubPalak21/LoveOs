from __future__ import annotations
from dataclasses import dataclass
from typing import Dict, List, Tuple, Iterable, Optional
import csv

try:
    from sklearn.linear_model import LogisticRegression
    _HAS_SK = True
except Exception:
    _HAS_SK = False

# Map dataset column names → OCEAN traits
TRAIT_MAP = {
    "openness_score": "O",
    "conscientiousness_score": "C",
    "extraversion_score": "E",
    "agreeable_score": "A",
    "neuroticism_score": "N"
}
TRAITS = list(TRAIT_MAP.values())

@dataclass(frozen=True)
class User:
    id: str
    traits: Dict[str, float]

    def vector(self) -> List[float]:
        return [float(self.traits[t]) for t in TRAITS]

def clamp01(x: float) -> float:
    return max(0.0, min(1.0, x))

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

def load_users_from_csv(path: str) -> List[User]:
    users = []
    with open(path, "r", newline="") as f:
        reader = csv.DictReader(f)
        for row in reader:
            traits = {
                "O": float(row["openness_score"]),
                "C": float(row["conscientiousness_score"]),
                "E": float(row["extraversion_score"]),
                "A": float(row["agreeable_score"]),
                "N": float(row["neuroticism_score"])
            }
            users.append(User(row["case_id"], traits))
    return users

def new_user_match(new_user: User, existing_users: List[User], matcher: KnowledgeBasedMatcher, top_k: int = 5):
    ranked = matcher.rank_partners(new_user, existing_users, top_k=top_k)
    print(f"\n=== Compatibility results for {new_user.id} ===")
    for partner, score, reasons in ranked:
        print(f"{partner.id:>7} | {score*100:.1f}% compatible")
        for r in reasons[:2]:
            print("   -", r)
        print()

if __name__ == "__main__":  
    users = load_users_from_csv("big_five_scores_sampled_1000.csv")
    matcher = KnowledgeBasedMatcher()

    new = User("new_guy", {"O":0.60,"C":0.70,"E":0.50,"A":0.80,"N":0.40})

    new_user_match(new, users, matcher, top_k=5)
