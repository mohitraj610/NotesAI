# NotesAI

A Jetpack Compose Android app to take notes by category and query them using OpenAI. Built with Hilt, Room, Navigation Compose, and the `com.aallam.openai` Kotlin client.

## Features
- Add and categorize notes
- Voice/query screen powered by OpenAI
- Clean Material 3 UI

## Tech Stack
- Kotlin, Jetpack Compose, Material 3
- Hilt (DI), Room (Persistence), Navigation Compose
- OpenAI Kotlin client (`com.aallam.openai:openai-client`)

## Screenshots

<img src="screenshots/HomeScreen.png" width="360" />
<img src="screenshots/CategoryScreen.png" width="360" />
<img src="screenshots/BeforeNote.png" width="360" />
<img src="screenshots/AddNoteAISuggestion.png" width="360" />
<img src="screenshots/BeforeQuery.png" width="360" />
<img src="screenshots/AfterQuery.png" width="360" />
<img src="screenshots/VoiceScreen.png" width="360" />

## Demo Video

- See `screenshots/AppWorkFlow.mp4` in the repo.

## Getting Started

1) Prerequisites
- Android Studio Koala+ and JDK 17
- Android SDK 35

2) Clone and open in Android Studio

3) Configure your OpenAI API key (not committed):
- Create or edit `local.properties` at the project root and add:

```
OPENAI_API_KEY=sk-REPLACE_ME
```

Alternatively, you can set an environment variable before building:
- Windows (Powershell): `setx OPENAI_API_KEY "sk-REPLACE_ME"`
- macOS/Linux: `export OPENAI_API_KEY="sk-REPLACE_ME"`

4) Build and run

## Security/Secrets
- The app reads the key from `BuildConfig.OPENAI_API_KEY`, populated from `local.properties` or the `OPENAI_API_KEY` environment variable.
- `local.properties` is ignored by Git via `.gitignore`.

If you previously hardcoded a key, revoke it in the OpenAI dashboard and generate a new one.

## Project Structure
- `app/src/main/java/com/github/notesai` contains the app code
- `repository/OpenAIImpl.kt` uses the key from `BuildConfig`
- `screenshots/` includes PNGs and the demo MP4

