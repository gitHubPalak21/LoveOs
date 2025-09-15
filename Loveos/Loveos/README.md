# Loveos - The Compatibility Engine

A modern Android dating app built with Kotlin and Jetpack Compose, featuring Firebase integration and clean architecture principles.

## 🚀 Features

- **Multi-step Onboarding Flow**: 4-step user registration with personal info, cultural background, relationship intentions, and photo upload
- **Personality Quizzes**: Interactive quizzes to understand user compatibility preferences
- **Dashboard**: Central hub showing recommended matches and profile progress
- **Bonding Tips**: Expert relationship advice and bonding activities
- **AI Assistant**: Chat-style FAQ system with relationship guidance
- **Bottom Navigation**: Clean 5-tab navigation (Onboarding, Quizzes, Dashboard, Bonding, Assistant)

## 🏗️ Architecture

- **Clean Architecture**: MVVM pattern with domain, data, and presentation layers
- **Jetpack Compose**: Modern declarative UI framework
- **Firebase Integration**: Authentication, Firestore database, and Storage
- **Hilt Dependency Injection**: For clean dependency management
- **StateFlow**: Reactive state management

## 📱 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose + Material 3
- **Architecture**: MVVM + Clean Architecture
- **Navigation**: Jetpack Navigation Compose
- **Backend**: Firebase (Auth, Firestore, Storage)
- **Dependency Injection**: Hilt
- **State Management**: ViewModel + StateFlow

## 🛠️ Setup Instructions

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 11 or higher
- Android SDK API 24+

### Firebase Setup
1. Create a new Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app to your Firebase project
3. Use package name: `com.example.loveos`
4. Download the `google-services.json` file
5. Replace the placeholder `google-services.json` in `app/` directory with your actual file
6. Enable the following Firebase services:
   - **Authentication** (Anonymous sign-in)
   - **Firestore Database**
   - **Storage**

### Installation
1. Clone or download the project
2. Open in Android Studio
3. Replace `app/google-services.json` with your Firebase configuration
4. Sync the project with Gradle files
5. Run the app on an emulator or physical device

## 📂 Project Structure

```
app/
├── src/main/java/com/example/loveos/
│   ├── data/
│   │   └── repository/          # Firebase repositories
│   ├── domain/
│   │   └── model/              # Data models
│   ├── di/                     # Hilt modules
│   ├── navigation/             # Navigation setup
│   ├── ui/
│   │   ├── splash/             # Splash screen
│   │   ├── onboarding/         # 4-step onboarding flow
│   │   ├── quizzes/            # Personality quizzes
│   │   ├── dashboard/          # Main dashboard
│   │   ├── bonding/            # Relationship tips
│   │   ├── assistant/          # AI assistant
│   │   └── theme/              # App theming
│   ├── LoveosApplication.kt    # Hilt application
│   └── MainActivity.kt         # Main activity
```

## 🎨 UI Screens

### 1. Splash Screen
- Animated logo with gradient background
- Checks user authentication status
- Routes to onboarding or dashboard

### 2. Onboarding Flow
- **Step 1**: Basic info (name, age, gender, orientation)
- **Step 2**: Cultural and faith background
- **Step 3**: Relationship intentions
- **Step 4**: Profile photo upload (optional)

### 3. Dashboard
- Welcome message with user's name
- Profile completion progress
- Recommended matches (placeholder for now)
- Quick action buttons

### 4. Quizzes
- List of available personality quizzes
- Interactive quiz-taking interface
- Progress tracking and results storage

### 5. Bonding Tips
- Curated relationship advice
- Categorized tips with tags
- Expert guidance for building connections

### 6. Assistant
- FAQ-style interface
- Frequently asked questions highlighted
- Relationship guidance and dating tips

## 🔥 Firebase Collections

The app uses the following Firestore collections:

- `users`: User profiles and onboarding data
- `quizzes`: Personality quiz questions and metadata
- `quiz_results`: User quiz responses and scores
- `bonding_tips`: Relationship advice and tips
- `assistant_messages`: FAQ and guidance content

## 🚧 Future Enhancements

- **ML Recommendation Engine**: Replace placeholder matches with AI-powered compatibility matching
- **Real-time Chat**: In-app messaging between matched users
- **Advanced Filtering**: Location, age, and preference-based filtering
- **Photo Upload**: Actual image upload to Firebase Storage
- **Push Notifications**: Match notifications and engagement reminders
- **Video Profiles**: Short video introductions
- **Advanced Analytics**: User behavior and matching success metrics

## 🎯 Key Features Ready for ML Integration

The app is architected to easily integrate machine learning models:

- **Data Collection**: User profiles, quiz responses, and preferences are stored in Firestore
- **Placeholder Matches**: `ContentRepository.getPlaceholderMatches()` can be replaced with ML recommendations
- **Scoring System**: Quiz results include scoring mechanisms for compatibility analysis
- **Clean Architecture**: Domain layer ready for ML use cases and recommendation algorithms

## 🔧 Development Notes

- **Firebase Config**: The included `google-services.json` is a placeholder - replace with your actual Firebase configuration
- **Anonymous Auth**: Users are automatically signed in anonymously for demo purposes
- **Dummy Data**: Sample quizzes, bonding tips, and assistant messages are included
- **Material 3**: Uses the latest Material Design components and theming
- **Edge-to-Edge**: Modern Android UI with edge-to-edge display support

## 📝 License

This project is created for demonstration purposes. Feel free to use and modify as needed.

---

**Built with ❤️ using Kotlin and Jetpack Compose**
