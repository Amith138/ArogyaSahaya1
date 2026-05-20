# Arogya Sahaya Local - Healthcare Companion App

## Project Overview
**Arogya Sahaya Local** is an Android healthcare companion app designed for elderly patients in rural areas to manage medications, track vital signs, schedule ASHA health camp visits, and access emergency services.

## Features

### ✅ Implemented Features
1. **Medical Profile Management**
   - Store user basic info (age, chronic conditions, emergency contact)
   
2. **Pill Reminder System**
   - Add medications with name, dosage, and times (Morning/Afternoon/Night)
   - Schedule alarms that trigger even in Doze mode
   - Uses AlarmManager for reliable notifications
   
3. **Vital Log Tracking**
   - Track Blood Pressure, Heart Rate, and Glucose levels
   - 7-day trend visualization using MPAndroidChart library
   - Line charts for BP (Systolic & Diastolic) and Heart Rate
   
4. **ASHA Connect Calendar**
   - Schedule local health camp events
   - Set reminders for upcoming visits
   - Mark events as completed
   
5. **Emergency SOS Mode**
   - Large SOS button for emergency calls
   - Quick dial to emergency contact or 108 (India emergency number)
   - High-contrast UI for elderly accessibility
   
6. **Data Persistence**
   - Room Database for local storage
   - Repository Pattern implementation
   - All data stored locally on device

## Technical Stack

### Architecture
- **Pattern**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Database**: Room Database (SQLite)
- **Async Operations**: Kotlin Coroutines
- **UI**: Material Design Components

### Key Libraries
- AndroidX Core, AppCompat, ConstraintLayout
- Material Components (Material 3)
- Room Database (2.6.1)
- LiveData & ViewModel (Lifecycle 2.7.0)
- Navigation Component (2.7.6)
- WorkManager (2.9.0) for background alarms
- MPAndroidChart (3.1.0) for data visualization
- Kotlin Coroutines (1.7.3)

### Minimum Requirements
- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## Setup Instructions

### 1. Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34
- Gradle 8.2+

### 2. Open Project in Android Studio
1. Extract the ZIP file
2. Open Android Studio
3. Select **File → Open**
4. Navigate to the extracted `ArogyaSahayaLocal` folder
5. Click **OK**

### 3. Sync Project
1. Android Studio will automatically detect the Gradle files
2. Click **Sync Now** when prompted
3. Wait for Gradle sync to complete (may take 2-5 minutes on first run)

### 4. Build the Project
1. Click **Build → Make Project** (or press Ctrl+F9 / Cmd+F9)
2. Ensure there are no build errors

### 5. Run the App
1. Connect an Android device (API 24+) OR start an emulator
2. Click the **Run** button (green play icon) or press Shift+F10
3. Select your device/emulator
4. The app will install and launch

## Project Structure

```
app/
├── src/main/
│   ├── java/com/healthcare/arogyasahaya/
│   │   ├── data/
│   │   │   ├── dao/          # Data Access Objects
│   │   │   ├── database/     # Room Database
│   │   │   ├── entity/       # Database Entities
│   │   │   └── repository/   # Repository Pattern
│   │   ├── ui/
│   │   │   ├── home/         # Home Fragment
│   │   │   ├── pills/        # Medication Management
│   │   │   ├── vitals/       # Vital Logs & Charts
│   │   │   ├── asha/         # ASHA Events Calendar
│   │   │   └── emergency/    # Emergency SOS
│   │   ├── utils/            # Alarm, Notification helpers
│   │   ├── viewmodel/        # ViewModels
│   │   └── MainActivity.kt
│   ├── res/
│   │   ├── layout/           # XML Layouts
│   │   ├── drawable/         # Icons & Graphics
│   │   ├── values/           # Colors, Strings, Themes
│   │   ├── menu/             # Bottom Navigation Menu
│   │   └── xml/              # Backup rules
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## Success Criteria ✅

1. ✅ **Notifications trigger accurately even in "Doze" mode**
   - Uses `setExactAndAllowWhileIdle()` for alarms
   - Handles Android 12+ exact alarm permissions

2. ✅ **Vital Log generates a 7-day trend graph**
   - MPAndroidChart LineChart implementation
   - Separate charts for BP and Heart Rate

3. ✅ **High-contrast colors and large fonts for accessibility**
   - Base text size: 18sp
   - Titles: 22sp-28sp
   - Card-based UI with clear visual hierarchy

4. ✅ **Repository Pattern for data handling**
   - Clean separation: DAO → Repository → ViewModel → UI
   - Coroutines for async operations

## Permissions Required

- `POST_NOTIFICATIONS` - For medication/event reminders (Android 13+)
- `SCHEDULE_EXACT_ALARM` - For precise alarm scheduling
- `USE_EXACT_ALARM` - Alternative for exact alarms
- `WAKE_LOCK` - Wake device for alarms
- `RECEIVE_BOOT_COMPLETED` - Reschedule alarms after reboot
- `CALL_PHONE` - Emergency calling (optional, falls back to dialer)
- `VIBRATE` - Vibration for notifications

## Testing the App

### Test Medication Reminders
1. Go to **Pills** tab
2. Click **+** button
3. Add a medication with times close to current time
4. Wait for notification to appear

### Test Vital Tracking
1. Go to **Vitals** tab
2. Click **+** button
3. Enter BP, Heart Rate values
4. Add 7+ entries to see the trend graph

### Test ASHA Events
1. Go to **ASHA** tab
2. Click **+** button
3. Schedule an event
4. Mark it complete when done

### Test Emergency
1. Go to **Emergency** tab
2. Set emergency contact in profile first
3. Test SOS button (will prompt before calling)

## Troubleshooting

### Gradle Sync Fails
- Check internet connection
- Update Gradle: **File → Project Structure → Project → Gradle Version**
- Invalidate caches: **File → Invalidate Caches / Restart**

### Notifications Not Working
- Grant notification permission in app settings
- On Android 12+: Grant "Alarms & reminders" permission
- Disable battery optimization for the app

### Charts Not Displaying
- Add at least 2-3 vital log entries
- Check that values are > 0
- Scroll down to see both charts

## Future Enhancements (Not Implemented)
- SMS integration for ASHA workers
- Prescription photo upload
- Multi-language support (Hindi, regional languages)
- Offline data sync with health centers
- Medicine stock tracking

## License
Educational project for healthcare accessibility in rural India.

## Contact
For issues or questions, refer to the project documentation.
