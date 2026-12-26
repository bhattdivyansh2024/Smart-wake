SMART WAKE – NATIVE ANDROID PROJECT SOURCE

Yeh native Android project source hai, ready-made APK nahi.

Included:
- Native Android Java UI with dark theme
- AlarmManager exact alarm scheduling
- Vibration patterns with 5 selectable levels
- Progressive/repeating vibration preference
- Maths, timed walking, confirmation challenges
- Any one / All selected mode and Allow All
- QR feature excluded
- Boot receiver attempts to restore a future scheduled alarm

Important limitations / testing:
1. This source has NOT been compiled or tested on a physical phone in this environment.
2. Walking challenge currently uses a timed 30-second walk prompt, not verified step-counter sensor data.
3. Alarm scheduling and full-screen display behavior vary by Android version and manufacturer.
4. Exact alarm permission, notification permission, and activity recognition permissions may require user approval.
5. Vibration intensity is represented by vibration pulse duration/pattern; Android hardware may not expose true amplitude control on every device.
6. Test thoroughly before depending on this as your only wake-up alarm.

Build:
- Open this folder in Android Studio.
- Allow Gradle sync.
- Build > Build Bundle(s) / APK(s) > Build APK(s).
- Install the generated app-debug.apk on your Android phone.

Package: com.example.smartwake
Minimum Android: 6.0 (API 23)
