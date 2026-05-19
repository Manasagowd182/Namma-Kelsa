# Namma-Kelsa Android App (Kotlin)

This is a "Dignity-First" labor marketplace app built with Kotlin, Firebase, and Material Design 3.

## Features
- **Worker Profiles**: Showcase skill type, daily rate, and photo.
- **Availability Toggle**: Real-time "Available for Work Today" switch.
- **Customer Search**: Filter workers by skill (Painter, Tiler, etc.) and see availability instantly.
- **Direct Dial**: Call workers directly from their profile with one click.
- **Past Work Gallery**: Showcase recent works.

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Material Design 3 (XML Views)
- **Database**: Firebase Firestore
- **Storage**: Firebase Storage (Photos)
- **Image Loading**: Glide

## How to run in Android Studio
1. **Download this project** as a ZIP.
2. **Open Android Studio** and select "Open" then choose this root directory.
3. **Firebase Setup**:
   - The Firebase project has been provisioned (ID: `gen-lang-client-0528220779`).
   - You need to download `google-services.json` from the Firebase Console for this project and place it in the `app/` folder.
   - Ensure you have enabled **Anonymous Auth** or **Google Sign-In** in the Firebase Console.
4. **Connect Device**: Connect your Android phone via USB and enable USB Debugging.
5. **Run**: Click the green "Run" button in Android Studio.

## Project Structure
- `app/src/main/java`: Kotlin source code.
- `app/src/main/res/layout`: UI layout files.
- `app/build.gradle.kts`: Dependencies and configuration.
- `firestore.rules`: Security rules for the database.
