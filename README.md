# NihongoBuddy

A lightweight Android app that helps you retain Japanese vocabulary, Kanji, and sentences through **WhatsApp-style interactive notifications** — quiz yourself straight from the notification shade without opening the app.

## Features (MVP)

- **WhatsApp-style Quick-Reply Notifications (`MessagingStyle` + `RemoteInput`)**
  - **`Don't know`** reveals the hiragana reading and English meaning in place and resets the card's SRS box.
  - **`I know this`** updates the notification into a quick-reply prompt, randomly picking between two modes:
    - **Reading mode (romaji → hiragana):** Type romaji on your normal keyboard; a local WanaKana-style converter transforms it to hiragana and grades it automatically (with particle equivalence `は↔わ`, `へ↔え`, `を↔お`).
    - **Meaning mode (English):** Type the English meaning first, then self-grade (`Got it` / `Missed it`) against the reference translation — Anki-style, instant, and offline.
- **Personal Word Bank (Room / SQLite)**
  - Add single words (`kanji`, `reading`, `meaning`) or paste a multi-line list (`食べる - たべる - to eat`).
  - Pre-seeded with starter vocabulary and sentences adapted from `NihongoFlow`.
- **Optional AI Sentence Generation (Gemini API)**
  - Paste a Gemini API key in **Settings** and tap **AI +5** on the **Quiz** tab to generate fresh, varied sentences from your word bank (stored locally for fast, offline notifications).
- **Spaced Repetition & Scheduled Reminders (`WorkManager`)**
  - Simple Leitner-box scheduling (`Box 0`–`Box 7`).
  - Configurable active hours and reminder interval.
- **Night Mode**
  - Choose `System`, `Light`, or `Dark` appearance in **Settings**.

## Tech Stack

- **Kotlin** + **Jetpack Compose** (Material 3)
- **Room** (local SQLite database)
- **WorkManager** (background reminder scheduling)
- **Android Notifications** (`MessagingStyle`, `NotificationCompat.Action`, `RemoteInput`)
- **Gemini REST API** (optional batch sentence generator via `HttpURLConnection`)

## Getting Started

### Requirements
- JDK 17 (e.g., Eclipse Temurin 17)
- Android Studio / Android SDK (`compileSdk 35`, `minSdk 26`)

### Build & Run
1. Open the project in Android Studio, or build from PowerShell:
   ```powershell
   .\gradlew.bat assembleDebug
   ```
2. Install onto a connected device or running emulator:
   ```powershell
   adb install -r app\build\outputs\apk\debug\app-debug.apk
   ```
3. Grant notification permission when prompted, open the **Quiz** tab, and tap **Send Quiz Now** to try the notification flow immediately.

## Project Structure

```
app/src/main/java/com/nihongobuddy/app/
├── data/           # Room entities, DAO, DB, starter seed data, SettingsStore
├── domain/         # RomajiToKana converter, SrsScheduler, GeminiSentenceClient
├── notifications/  # NotificationHelper, QuizActionReceiver, ReminderWorker
└── ui/             # Theme (light/dark), MainViewModel, MainScreen (Quiz / Words / Settings)
```

## Planned Next Steps

- Bundled offline **JMdict** dictionary for `taberu`/`tabemasu` autocomplete and input validation when adding words
- Optional AI auto-grading toggle for English meaning replies
- Import/export (CSV / Markdown) for class notes
