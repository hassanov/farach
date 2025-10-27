# LinguaLearn - Quick Start Guide

Get up and running with LinguaLearn in 5 minutes!

## 🚀 Quick Setup (5 Minutes)

### Step 1: Open Project (1 min)
```bash
# Open Android Studio
# File > Open > Select LanguageLearningApp folder
# Wait for Gradle sync to complete
```

### Step 2: Firebase Setup (2 min)
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create new project: "LinguaLearn"
3. Add Android app with package: `com.languagelearning.app`
4. Download `google-services.json`
5. Replace file in `app/` directory

### Step 3: Enable Firebase Services (1 min)
- **Authentication**: Enable Email/Password
- **Firestore**: Create database in test mode
- **Storage**: Enable in test mode

### Step 4: Run App (1 min)
1. Connect Android device or start emulator
2. Click Run button (green play icon)
3. Wait for app to install and launch

## 📱 First Run Experience

### 1. Welcome Screen
- Watch the multilingual greeting animation
- Click "Let's Begin"

### 2. Create Account
- Enter your details:
  - Name: John Doe
  - Username: johndoe
  - Email: john@example.com
  - Age: 25
  - Password: Test123456
- Click "Create Account"

### 3. Select Languages
- **Native Language**: Choose English
- **Target Languages**: Select Spanish, French, German
- Click "Start Learning"

### 4. Explore Dashboard
- View your stats (Streak, Points, Badges)
- See your active courses
- Check daily goal progress

### 5. Start First Lesson
- Tap on Spanish course
- Complete the quiz
- Earn your first points!

## 🎯 Key Features to Try

### ✅ Must Try Features
1. **Complete a Lesson**: Earn 10 points
2. **Check Achievements**: See unlocked badges
3. **View Profile**: Check your stats
4. **Change Settings**: Toggle dark mode
5. **Daily Goal**: Track your progress

### 🎨 UI Highlights
- **Smooth Animations**: Notice the transitions
- **Material Design 3**: Modern, clean interface
- **Dark Mode**: Toggle in settings
- **Responsive**: Works on all screen sizes

## 🛠️ Development Mode

### Test Accounts
```
Email: test@lingualearn.com
Password: Test123456
```

### Test Ad Units
The app uses AdMob test ad units by default:
- Banner: Test ads will show
- Interstitial: Test ads (not implemented in UI yet)
- Rewarded: Test ads (not implemented in UI yet)

### Debug Features
- Logcat: View app logs
- Layout Inspector: Inspect UI
- Database Inspector: View Room data
- Network Profiler: Monitor API calls

## 📝 Common Tasks

### Add New Language
1. Open `Language.kt`
2. Add to `availableLanguages` list
3. Add greeting to `greetings` map

### Customize Colors
1. Open `Color.kt`
2. Modify color values
3. Rebuild app

### Add New Screen
1. Create screen file in `ui/screens/`
2. Add route in `Screen.kt`
3. Add composable in `NavGraph.kt`

### Modify Lesson Content
1. Open `LessonScreen.kt`
2. Update `questions` list
3. Add more questions

## 🐛 Troubleshooting

### App Won't Build
```bash
# Clean and rebuild
./gradlew clean
./gradlew build
```

### Firebase Error
- Check `google-services.json` is in `app/` folder
- Verify package name matches Firebase console
- Rebuild project

### Ads Not Showing
- Test ads may take time to load
- Check internet connection
- Verify AdMob app ID in `AndroidManifest.xml`

### Gradle Sync Failed
- Check internet connection
- Update Gradle: File > Project Structure
- Invalidate caches: File > Invalidate Caches / Restart

## 📚 Next Steps

### Learn More
1. Read [README.md](README.md) for overview
2. Check [FEATURES.md](FEATURES.md) for feature details
3. Review [SETUP_GUIDE.md](SETUP_GUIDE.md) for detailed setup

### Customize App
1. Change app name in `strings.xml`
2. Update colors in `Color.kt`
3. Add your logo/icon
4. Modify lesson content

### Deploy to Play Store
1. Generate signed APK
2. Create Play Store listing
3. Upload APK/AAB
4. Submit for review

## 🎓 Learning Resources

### Android Development
- [Android Developers](https://developer.android.com/)
- [Jetpack Compose Tutorial](https://developer.android.com/jetpack/compose/tutorial)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)

### Firebase
- [Firebase Android Setup](https://firebase.google.com/docs/android/setup)
- [Firestore Guide](https://firebase.google.com/docs/firestore)
- [Firebase Auth](https://firebase.google.com/docs/auth)

### Material Design
- [Material Design 3](https://m3.material.io/)
- [Compose Material 3](https://developer.android.com/jetpack/compose/designsystems/material3)

## 💡 Pro Tips

1. **Use Compose Preview**: See UI changes instantly
2. **Enable Live Edit**: Real-time code updates
3. **Use Logcat Filters**: Find logs faster
4. **Keyboard Shortcuts**: Learn Android Studio shortcuts
5. **Git Branches**: Use feature branches for development

## 🤝 Get Help

### Resources
- **Documentation**: Check docs folder
- **Issues**: GitHub Issues for bugs
- **Discussions**: GitHub Discussions for questions
- **Stack Overflow**: Tag with `android` and `jetpack-compose`

### Contact
- Email: support@lingualearn.com
- GitHub: [Repository URL]
- Discord: [Server Invite] (coming soon)

## ✨ What's Next?

### Immediate
- [ ] Complete your first lesson
- [ ] Unlock your first achievement
- [ ] Maintain a 3-day streak

### This Week
- [ ] Complete A1 Level 1
- [ ] Earn 100 points
- [ ] Try all lesson types

### This Month
- [ ] Complete A1 Level
- [ ] Unlock 5 achievements
- [ ] Maintain 30-day streak

---

**Ready to start learning?** 🚀

Open the app and begin your language learning journey!

**Questions?** Check the [SETUP_GUIDE.md](SETUP_GUIDE.md) for detailed instructions.

**Found a bug?** Report it in GitHub Issues.

**Have an idea?** Share it in GitHub Discussions.

---

Happy Learning! 🌍📚✨
