# Direct WhatsApp

A small Android application (Gradle-based) that provides sending  Message To Unsaved Number in WhatsApp.

## Summary
This project contains an Android app with custom widgets and resources under `app/src/main`. The build uses Gradle and the app produces debug/release builds in `app/build`. The project includes custom UI classes in `app/src/main/java/android/widget/` and additional app code under `app/src/main/java/subham/`.

## Key features
- Custom widgets: `AutoComplete`, `Blink`, `EditTextCustom` (located in `app/src/main/java/android/widget/`).
- App resources: layouts, drawables, fonts and styles in `app/src/main/res/`.
- Gradle-based build with debug and release outputs under `app/build/`.

## Prerequisites
- JDK 11+ (or compatible with your Android Gradle Plugin version)
- Android SDK & Platform tools
- Android Studio (recommended) or command-line Gradle
- Gradle wrapper is included (`./gradlew`)

## Build & run
- Recommended: Open the project in Android Studio and run on a device or emulator.

- From the command line (Linux/macOS):

  ./gradlew assembleDebug

  The APK will be available in `app/build/outputs/apk/`.

## Project layout
- `app/` — Android app module
  - `src/main/java/android/widget/` — custom widget classes
  - `src/main/java/subham/` — application packages
  - `src/main/res/` — drawables, layouts, values, fonts
  - `build/` — generated build artifacts (do not edit)

## Notes
- If you intend to sign a release APK, configure signing in `app/build.gradle` and keep keys secure.
- ProGuard/Minify mapping and logs exist in `app/build/` for release builds.

## Contributing
Feel free to open issues or submit pull requests with clear descriptions and small, focused changes.


