# LinguaLearn Setup Guide

This guide will help you set up and run the LinguaLearn Android app on your development machine.

## Prerequisites

### Required Software

1. **Android Studio Hedgehog (2023.1.1) or later**
   - Download from: https://developer.android.com/studio
   - Install with default settings

2. **Java Development Kit (JDK) 17**
   - Android Studio includes JDK, but you can also download from: https://adoptium.net/

3. **Android SDK**
   - Minimum SDK: API 24 (Android 7.0)
   - Target SDK: API 34 (Android 14)
   - Install via Android Studio SDK Manager

### Optional but Recommended

- Git for version control
- Physical Android device for testing (recommended over emulator)

## Step-by-Step Setup

### 1. Project Setup

```bash
# Clone the repository
git clone <repository-url>
cd LanguageLearningApp

# Open in Android Studio
# File > Open > Select LanguageLearningApp folder
```

### 2. Firebase Configuration

#### Create Firebase Project

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Add project"
3. Enter project name: "LinguaLearn" (or your preferred name)
4. Disable Google Analytics (optional for development)
5. Click "Create project"

#### Add Android App to Firebase

1. In Firebase Console, click "Add app" > Android icon
2. Enter package name: `com.languagelearning.app`
3. Enter app nickname: "LinguaLearn"
4. Leave SHA-1 empty for now (required later for Google Sign-In)
5. Click "Register app"

#### Download Configuration File

1. Download `google-services.json`
2. Place it in: `LanguageLearningApp/app/google-services.json`
3. Replace the existing placeholder file

#### Enable Firebase Services

**Authentication:**
1. Go to Firebase Console > Authentication
2. Click "Get started"
3. Enable "Email/Password" sign-in method
4. Enable "Google" sign-in method (optional)
   - For Google Sign-In, you'll need to add SHA-1 certificate fingerprint

**Cloud Firestore:**
1. Go to Firebase Console > Firestore Database
2. Click "Create database"
3. Start in "Test mode" (for development)
4. Choose a location close to your users
5. Click "Enable"

**Cloud Storage:**
1. Go to Firebase Console > Storage
2. Click "Get started"
3. Start in "Test mode"
4. Click "Done"

**Analytics:**
1. Go to Firebase Console > Analytics
2. Click "Enable Analytics"

### 3. AdMob Configuration

#### Create AdMob Account

1. Go to [AdMob Console](https://apps.admob.com/)
2. Sign in with Google account
3. Accept terms and conditions

#### Create App in AdMob

1. Click "Apps" in sidebar
2. Click "Add app"
3. Select "Android"
4. Enter app name: "LinguaLearn"
5. Click "Add"

#### Create Ad Units

Create the following ad units:

**Banner Ad:**
1. Click "Ad units" > "Add ad unit"
2. Select "Banner"
3. Name: "Dashboard Banner"
4. Click "Create ad unit"
5. Copy the Ad Unit ID

**Interstitial Ad:**
1. Click "Add ad unit"
2. Select "Interstitial"
3. Name: "Lesson Interstitial"
4. Click "Create ad unit"
5. Copy the Ad Unit ID

**Rewarded Ad:**
1. Click "Add ad unit"
2. Select "Rewarded"
3. Name: "Bonus Points Reward"
4. Click "Create ad unit"
5. Copy the Ad Unit ID

#### Update Ad IDs in Code

Replace test IDs with your actual IDs:

**In `AndroidManifest.xml`:**
```xml
<meta-data
    android:name="com.google.android.gms.ads.APPLICATION_ID"
    android:value="ca-app-pub-XXXXXXXXXXXXXXXX~YYYYYYYYYY"/>
```

**In `AdBanner.kt`:**
```kotlin
adUnitId = "ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY"
```

### 4. Google Sign-In Setup (Optional)

#### Get SHA-1 Certificate Fingerprint

**For Debug:**
```bash
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

**For Release:**
```bash
keytool -list -v -keystore /path/to/your/keystore.jks -alias your-key-alias
```

#### Add SHA-1 to Firebase

1. Go to Firebase Console > Project Settings
2. Scroll to "Your apps"
3. Click on your Android app
4. Click "Add fingerprint"
5. Paste SHA-1 certificate fingerprint
6. Click "Save"

#### Download Updated google-services.json

1. In Firebase Console, download the updated `google-services.json`
2. Replace the file in `app/` directory

### 5. Build Configuration

#### Gradle Sync

1. Open Android Studio
2. Click "Sync Project with Gradle Files" (elephant icon)
3. Wait for sync to complete
4. Resolve any dependency issues

#### Build Variants

- **Debug**: For development and testing
- **Release**: For production deployment

Select build variant: View > Tool Windows > Build Variants

### 6. Running the App

#### On Emulator

1. Open AVD Manager: Tools > Device Manager
2. Create a new virtual device:
   - Device: Pixel 6
   - System Image: API 34 (Android 14)
   - AVD Name: Pixel_6_API_34
3. Click "Run" (green play button)
4. Select your emulator

#### On Physical Device

1. Enable Developer Options on your device:
   - Go to Settings > About Phone
   - Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Settings > Developer Options > USB Debugging
3. Connect device via USB
4. Click "Run"
5. Select your device

### 7. Testing

#### Test User Accounts

For development, create test accounts:
- Email: test@lingualearn.com
- Password: Test123456

#### Test Features

1. **Welcome Screen**: Verify multilingual animation
2. **Sign Up**: Create a new account
3. **Language Selection**: Select native and target languages
4. **Dashboard**: Check progress display
5. **Lessons**: Complete a sample lesson
6. **Achievements**: View unlocked badges
7. **Profile**: Check user statistics

### 8. Troubleshooting

#### Common Issues

**Gradle Sync Failed:**
- Check internet connection
- Update Gradle: File > Project Structure > Project
- Invalidate caches: File > Invalidate Caches / Restart

**Firebase Connection Error:**
- Verify `google-services.json` is in correct location
- Check package name matches Firebase configuration
- Rebuild project: Build > Rebuild Project

**AdMob Ads Not Showing:**
- Test ads may take time to load
- Check AdMob account is active
- Verify Ad Unit IDs are correct

**App Crashes on Launch:**
- Check Logcat for error messages
- Verify all dependencies are installed
- Clean and rebuild: Build > Clean Project > Rebuild Project

#### Getting Help

- Check Android Studio Logcat for error messages
- Review Firebase Console for backend errors
- Consult official documentation:
  - [Android Developers](https://developer.android.com/)
  - [Firebase Documentation](https://firebase.google.com/docs)
  - [AdMob Help](https://support.google.com/admob)

## Development Tips

### Code Style

- Follow Kotlin coding conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep functions small and focused

### Version Control

```bash
# Create feature branch
git checkout -b feature/your-feature-name

# Commit changes
git add .
git commit -m "Add: your feature description"

# Push to remote
git push origin feature/your-feature-name
```

### Performance

- Use Compose Preview for UI development
- Profile app with Android Profiler
- Optimize images and assets
- Minimize network calls

### Security

- Never commit API keys or secrets
- Use BuildConfig for sensitive data
- Enable ProGuard for release builds
- Implement proper error handling

## Next Steps

1. Customize app branding (colors, logo, name)
2. Add more lesson content
3. Implement speech recognition
4. Add social features
5. Prepare for Play Store release

## Resources

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)
- [Firebase Android SDK](https://firebase.google.com/docs/android/setup)
- [AdMob Android Guide](https://developers.google.com/admob/android/quick-start)

---

Happy coding! 🚀
