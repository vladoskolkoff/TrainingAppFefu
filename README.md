# TrainingAppFefu

An Android fitness and activity tracking application written in Kotlin (`university.fefu.trainingappfefu`).

## Features

- **Onboarding & Authentication**: Welcome screen (`Welcome_Activity`), login (`Login_Activity`), and user registration (`Activity_Registration`).
- **Activity Tracking & History**: Browse current and past workouts across `Activity_List_Fragment`, `Past_Fragment`, and `In_Active_Activity_Fragment`.
- **Create & Inspect Activities**: Start or log new activities (`Make_New_Activity_Fragment`) and view detailed activity metrics (`Activity_Details_Fragment`).
- **Statistics & Profile Management**: Activity statistics view (`Fragment_Statistics`), profile editing (`Edit_Profile_Fragment`), and password update flow (`Make_Another_Password_Fragment`).
- **Local Persistence**: Stores user and activity data locally using Android Room (`data/`).

## Tech Stack

- **Language**: Kotlin
- **Android SDK**: `minSdk 21`, `compileSdk 35`, `targetSdk 35`
- **UI**: AndroidX (`AppCompat`, `ConstraintLayout`), Material Components, ViewBinding
- **Storage & Async**: Room (`2.7.1`) with KSP, Kotlin Coroutines (`1.8.0`), Gson (`2.13.1`)

## Getting Started

1. Open the project in Android Studio, or build from the command line:
   ```bash
   ./gradlew assembleDebug
   ```
2. Run the app on an Android emulator or physical device.
