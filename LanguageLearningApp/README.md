# LinguaLearn - Android Language Learning App

A modern, interactive Android application that helps users learn new languages through personalized, engaging, and adaptive lessons.

## 🌟 Features

### Core Features
- **Multilingual Welcome Screen**: Animated splash screen displaying greetings in multiple languages
- **User Authentication**: Firebase-based authentication with email/password and social login support
- **Language Selection**: Choose native language and up to 3 target languages to learn
- **Adaptive Learning Dashboard**: Track progress, streaks, and achievements
- **Interactive Lessons**: Multiple lesson types including vocabulary, grammar, listening, speaking, reading, and writing
- **Gamification System**: Earn badges, points, and maintain daily streaks
- **Progress Tracking**: Detailed analytics showing learning progress from A1 to C2 levels
- **Assessment System**: Level-based exams with AI-powered feedback
- **AdMob Integration**: Monetization through banner, interstitial, and rewarded video ads

### Technical Features
- **Modern UI**: Material Design 3 with light/dark mode support
- **Smooth Animations**: Engaging transitions and interactive elements
- **Offline Support**: Room database for local data storage
- **Cloud Sync**: Firebase Firestore for real-time data synchronization
- **Responsive Design**: Optimized for phones and tablets

## 🏗️ Architecture

The app follows Clean Architecture principles with MVVM pattern:

```
app/
├── data/
│   ├── model/          # Data models
│   ├── repository/     # Data repositories
│   └── local/          # Room database
├── di/                 # Dependency injection (Hilt)
├── navigation/         # Navigation graph
├── ui/
│   ├── screens/        # UI screens
│   ├── components/     # Reusable components
│   └── theme/          # Material Design theme
└── MainActivity.kt
```

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material Design 3
- **Architecture**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt/Dagger
- **Navigation**: Navigation Compose
- **Backend**: Firebase (Auth, Firestore, Storage, Analytics)
- **Local Database**: Room
- **Async Operations**: Kotlin Coroutines & Flow
- **Monetization**: Google AdMob
- **Image Loading**: Coil
- **Animations**: Lottie

## 📋 Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK 24 (Android 7.0) or higher
- Firebase project setup

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/lingualearn.git
cd lingualearn
```

### 2. Firebase Setup

1. Create a new Firebase project at [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app to your Firebase project
3. Download `google-services.json` and place it in the `app/` directory
4. Enable the following Firebase services:
   - Authentication (Email/Password, Google Sign-In)
   - Cloud Firestore
   - Cloud Storage
   - Analytics

### 3. AdMob Setup

1. Create an AdMob account at [AdMob Console](https://apps.admob.com/)
2. Create an app and ad units
3. Replace the test Ad Unit IDs in the code with your actual IDs:
   - In `AndroidManifest.xml`: Replace the AdMob App ID
   - In `AdBanner.kt`: Replace the banner ad unit ID

### 4. Build and Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Connect an Android device or start an emulator
4. Click Run or press Shift + F10

## 📱 App Flow

1. **Welcome Screen**: Animated multilingual greeting
2. **Authentication**: Sign up or sign in
3. **Language Selection**: Choose native and target languages
4. **Dashboard**: View courses, progress, and achievements
5. **Lessons**: Complete interactive lessons
6. **Profile**: Track statistics and manage settings

## 🎨 Design Highlights

- **Color Scheme**: 
  - Primary: Indigo (#6366F1)
  - Secondary: Emerald (#10B981)
  - Accent: Amber (#F59E0B)
- **Typography**: System default with custom weights
- **Animations**: Smooth transitions with spring physics
- **Icons**: Material Icons Extended

## 🔐 Security

- Firebase Authentication for secure user management
- Encrypted local storage using Room
- Secure API key management
- ProGuard rules for code obfuscation

## 📊 Monetization Strategy

1. **Banner Ads**: Non-intrusive placement on dashboard
2. **Interstitial Ads**: Between lesson transitions
3. **Rewarded Video Ads**: Bonus points or skip waiting time
4. **Premium Subscription**: Ad-free experience (future feature)

## 🧪 Testing

Run unit tests:
```bash
./gradlew test
```

Run instrumented tests:
```bash
./gradlew connectedAndroidTest
```

## 📦 Build Release APK

```bash
./gradlew assembleRelease
```

The APK will be generated at: `app/build/outputs/apk/release/`

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Authors

- Your Name - Initial work

## 🙏 Acknowledgments

- Inspired by Duolingo, Babbel, and Busuu
- Material Design 3 guidelines
- Firebase documentation
- Android Jetpack Compose community

## 📞 Support

For support, email support@lingualearn.com or open an issue in the repository.

## 🗺️ Roadmap

- [ ] Speech recognition for pronunciation practice
- [ ] AI-powered personalized learning paths
- [ ] Social features (friends, leaderboards)
- [ ] Offline lesson downloads
- [ ] Video lessons with native speakers
- [ ] Community-created content
- [ ] Multi-platform support (iOS, Web)

---

Made with ❤️ for language learners worldwide
