# Smart Notes 🚀

Smart Notes is a premium, production-ready Android note-taking application built with modern Android development practices, Kotlin, and Jetpack Compose.

## 🌟 Features
- **Splash Screen**: Professional animated splash screen.
- **Modern Home Screen**: A clean dashboard to view all your notes, pinned items, and favorites.
- **Note Management**: Create, edit, and delete notes with a seamless editor.
- **Advanced Search**: Real-time search to instantly find any note.
- **Categorization**: Organize notes into Personal, Work, Study, Ideas, and more.
- **Pin & Favorite**: Keep important notes at the top or in your favorites list.
- **Material 3 Design**: Using the latest Material 3 components and dynamic theming.
- **Dark Mode Support**: Fully optimized for both light and dark themes.
- **Settings & About**: Manage your preferences and learn more about the app.
- **Offline First**: Fully functional offline using Room Database for local persistence.

## 🛠️ Tech Stack
- **Kotlin**: Modern programming language for Android.
- **Jetpack Compose**: Android's modern toolkit for building native UI.
- **MVVM Architecture**: Clean separation of concerns.
- **Hilt**: Dependency injection for Android.
- **Room Database**: Local data persistence.
- **StateFlow & ViewModel**: Reactive state management.
- **Navigation Compose**: Type-safe navigation between screens.
- **DataStore Preferences**: Lightweight data storage for user settings.

## 📂 Project Structure
```
com.smartnotes
├── data
│   ├── local         (Room Database, DAO, Type Converters)
│   ├── model         (Data Entities & Enums)
│   ├── preferences   (DataStore for settings)
│   └── repository    (Repository Pattern implementation)
├── di                (Hilt Modules for Dependency Injection)
├── navigation        (Compose NavGraph and Screen definitions)
├── ui
│   ├── components    (Reusable UI widgets: NoteCard, SearchBar, etc.)
│   ├── screens       (Splash, Home, Note Editor, Settings, About)
│   └── theme         (Material 3 Color, Type, and Theme definitions)
└── viewmodel         (ViewModels for each screen)
```

## 🏗️ Build & Installation

### Build Debug APK
To build the debug APK directly from the command line:
```bash
# On Windows
./gradlew.bat assembleDebug

# On macOS/Linux
./gradlew assembleDebug
```
The generated APK can be found at:
`app/build/outputs/apk/debug/app-debug.apk`

### Running with Android Studio
1. Open Android Studio (Iguana or newer recommended).
2. Select **Open** and navigate to this project folder.
3. Wait for the Gradle sync to complete.
4. Click **Run** (`Shift + F10`) to deploy on an emulator or physical device.

## 📱 Requirements
- Android 8.0 (API 26) and above.
- Internet (Optional, app works fully offline).

---
*Developed as a high-quality showcase of modern Android development.*
