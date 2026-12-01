# Quest Command Panel

A small Android application project intended to be opened in Android Studio and built as an APK for testing on a Meta Quest headset.

## What is included
- Landscape full-screen control panel
- Jump force, movement speed, and arm-reach sliders
- Local wall-climb and air-control toggles
- A validated local command parser (`jump_force = 15`, `move_speed = 6`, `arm_reach = 1.5`)
- Clear status messages when no game plugin is connected

## Important limitation
This is a standalone app UI, not a universal game injector or an in-game overlay. Quest does not provide a general mechanism for one ordinary APK to change arbitrary third-party games' physics. Each target game needs its own supported mod/plugin interface, and the game must permit that integration.

## Build
1. Install Android Studio with Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Let Gradle sync.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Find the output at `app/build/outputs/apk/debug/app-debug.apk`.
6. Install using SideQuest or `adb install app-debug.apk`.

The project uses Android Gradle Plugin 8.7.3 and Java. No APK binary is included because this environment does not have the Android SDK/Gradle toolchain installed.

## Build with GitHub Actions (no Android Studio needed)

1. Create a GitHub repository and upload the contents of this folder (including the hidden `.github` folder).
2. Open the repository's **Actions** tab.
3. If prompted, enable GitHub Actions for the repository.
4. Select **Build Quest APK** and click **Run workflow**.
5. Wait for the run to finish successfully.
6. Open the completed run and download the `quest-command-panel-apk` artifact.
7. Extract the downloaded artifact ZIP to get `app-debug.apk`.

The workflow builds with Java 17, Gradle 8.9, Android SDK Platform 35, and uploads the debug APK as an artifact.
