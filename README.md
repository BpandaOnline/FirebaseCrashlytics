# Firebase Crashlytics Demo

A native Android application built using Kotlin that demonstrates Firebase Crashlytics integration. The application allows users to manually generate a fatal crash and a non-fatal exception to understand how Firebase Crashlytics captures, reports, and tracks application errors.

## Project Overview

This project demonstrates how to integrate Firebase Crashlytics into an Android application for real-time crash reporting and error monitoring.

The application provides two main testing options:

- **Generate Fatal Crash:** Intentionally triggers an uncaught `NullPointerException`, causing the application to terminate. Firebase Crashlytics records it as a fatal crash.
- **Generate Non-Fatal Exception:** Intentionally generates a `NullPointerException`, catches the exception, and reports it to Firebase Crashlytics using `recordException()`. The application remains open.

The project also includes custom keys and logs to provide additional debugging information in Firebase Crashlytics.

## Features

- Firebase Crashlytics integration.
- Manual fatal crash generation.
- Manual non-fatal exception generation.
- Custom debugging keys.
- Crash and exception logging.
- Simple Android user interface.
- MVVM architecture with repository pattern.

## Technologies and Libraries Used

- **Language:** Kotlin
- **Platform:** Native Android
- **UI:** XML Layouts
- **Architecture:** MVVM
- **Firebase:** Firebase Crashlytics
- **Firebase Configuration:** Google Services Gradle Plugin
- **AndroidX:** AppCompat, Core KTX, Activity KTX
- **Lifecycle:** ViewModel and Lifecycle Runtime KTX
- **Material Design:** Material Components
- **Build System:** Gradle with Kotlin DSL
- **IDE:** Android Studio

## Project Structure

```text
app/
 └── src/main/
     ├── java/com/sourabbiswas/firebasecrashlytics/
     │   ├── CrashlyticsApplication.kt
     │   ├── data/
     │   │   └── repository/
     │   │       └── CrashlyticsRepositoryImpl.kt
     │   ├── domain/
     │   │   └── repository/
     │   │       └── CrashlyticsRepository.kt
     │   ├── presentation/
     │   │   └── main/
     │   │       ├── MainActivity.kt
     │   │       ├── CrashlyticsViewModel.kt
     │   │       ├── CrashlyticsViewModelFactory.kt
     │   │       └── CrashlyticsUiState.kt
     │   └── utils/
     │       └── CrashlyticsConstants.kt
     ├── res/
     │   ├── drawable/
     │   ├── layout/
     │   └── values/
     └── AndroidManifest.xml
```

## Setup and Build Instructions

### Prerequisites

- Android Studio
- JDK 11 or compatible Gradle JDK configuration
- Android SDK
- An Android device or emulator running Android 8.0 (API 26) or higher
- A Google account

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/Firebase-Crashlytics-Demo.git
```

Open the project in Android Studio.

### 2. Configure Firebase

1. Open the [Firebase Console](https://console.firebase.google.com/).
2. Create a new Firebase project or select an existing project.
3. Add an Android application to your Firebase project.
4. Use the following package name:

```text
com.sourabbiswas.firebasecrashlytics
```

5. Download the `google-services.json` file.
6. Place the downloaded file inside the `app/` directory.

```text
Firebase-Crashlytics-Demo/
 └── app/
     └── google-services.json
```

7. Enable Firebase Crashlytics for your project.
8. Ensure that the Google Services and Firebase Crashlytics Gradle plugins are configured.
9. Sync the project with Gradle files.

### 3. Build and Run

1. Open the project in Android Studio.
2. Wait for Gradle synchronization to finish.
3. Connect an Android device or start an emulator.
4. Click **Run** to install and launch the application.

Alternatively, build the debug APK using:

```bash
./gradlew assembleDebug
```

The APK will be generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Firebase Crashlytics Configuration

The application initializes Firebase Crashlytics through a custom `Application` class.

The following debugging information is configured:

| Custom Key | Description |
|---|---|
| `app_name` | Application name |
| `app_version` | Installed application version |
| `environment` | Testing environment |
| `screen` | Current screen |
| `action` | Action that generated the exception |
| `error_type` | Exception type |
| `test_mode` | Manual testing identifier |

Crashlytics logs are also added to help identify the action responsible for an exception.

The following Firebase Crashlytics methods are used:

```kotlin
FirebaseCrashlytics.getInstance()
    .setCustomKey("screen", "main_screen")

FirebaseCrashlytics.getInstance()
    .log("Application initialized successfully")

FirebaseCrashlytics.getInstance()
    .recordException(exception)
```

## Steps to Reproduce a Fatal Crash

1. Install and open the application.
2. Navigate to the main screen.
3. Tap the **Generate Fatal Crash** button.
4. The application intentionally accesses a null value using Kotlin's non-null assertion operator.
5. An uncaught `NullPointerException` occurs.
6. The application terminates.
7. Reopen the application with an active internet connection.
8. Open Firebase Console → Crashlytics.
9. Check the reported fatal crash and inspect its stack trace.

**Expected Result:** Firebase Crashlytics reports a fatal `NullPointerException`.

## Steps to Reproduce a Non-Fatal Exception

1. Open the application.
2. Navigate to the main screen.
3. Tap the **Generate Non-Fatal Exception** button.
4. The application intentionally generates a `NullPointerException`.
5. The exception is caught using a `try-catch` block.
6. The exception is sent to Firebase Crashlytics using `recordException()`.
7. The application remains open and displays a success message.
8. Reopen the application if needed and check Firebase Console → Crashlytics.

**Expected Result:** Firebase Crashlytics records a non-fatal `NullPointerException`, and the application continues running.

## Viewing Crash Reports in Firebase

1. Open [Firebase Console](https://console.firebase.google.com/).
2. Select your Firebase project.
3. Navigate to **Run → Crashlytics**.
4. Select your Android application.
5. Open the reported issues to inspect:
    - Exception type
    - Stack trace
    - Event details
    - Custom keys
    - Logs
    - Device and application information

**Note:** Crash reports may take some time to appear. Fatal reports are generally uploaded on the next application launch after the crash. Non-fatal reports are uploaded asynchronously.

## Assumptions and Known Limitations

- This application is designed for testing and educational purposes.
- Fatal crashes are intentionally generated and are not actual application defects.
- The non-fatal exception is deliberately caught so that the application can continue running.
- An active internet connection is required for uploading reports to Firebase.
- Firebase reporting may take some time to become visible in the console.
- A valid Firebase project and matching `google-services.json` configuration are required.
- The application uses test exceptions and should not be used to generate production crash reports.
- The project requires Android 8.0 (API 26) or higher.

## Security Notes

- Do not commit private keystore files or signing passwords.
- Do not commit sensitive credentials.
- Configure your own Firebase project and use its corresponding `google-services.json` file.
- Keep signing credentials secure.

## Author

**Sourab Biswas**

## License

This project is intended for educational and demonstration purposes.