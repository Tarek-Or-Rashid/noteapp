# 📝 Note Taking App

A modern, feature-rich Note Taking application built with **Kotlin** and **Jetpack Compose** using **MVVM architecture** and **Room Database**.

## ✨ Features

### Core Features
- ✅ **Add Notes** - Create new notes with title and description
- ✅ **Edit Notes** - Update existing notes
- ✅ **Delete Notes** - Remove notes with confirmation
- ✅ **Search Notes** - Real-time search by title or description
- ✅ **Persistent Storage** - Room Database for offline data storage

### Bonus Features
- ⭐ **Favorite Notes** - Mark/unmark notes as favorites
- 🎨 **Filter Favorites** - View only favorite notes
- 🌓 **Light/Dark Mode** - Automatic theme switching based on system settings
- 🎯 **Clean UI** - Material 3 Design with smooth animations

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Architecture:** MVVM (Model-View-ViewModel)
- **Database:** Room (SQLite)
- **Async Operations:** Coroutines & Flow
- **Navigation:** Navigation Compose
- **Design:** Material 3



## 🏗️ Project Structure

```
com.android.note/
├── data/
│   └── NoteDatabase.kt          # Room database setup
├── note/
│   ├── Note.kt                  # Entity class
│   ├── NoteDao.kt               # Database queries
│   └── NoteRepository.kt        # Data repository
├── viewmodel/
│   └── NoteViewModel.kt         # Business logic
├── ui/
│   ├── theme/
│   │   ├── components/
│   │   │   ├── NoteCard.kt     # Note item UI
│   │   │   └── SearchBar.kt    # Search component
│   │   └── screens/
│   │       ├── HomeScreen.kt   # Main screen
│   │       └── AddEditNoteScreen.kt
├── navigation/
│   └── NavGraph.kt              # Navigation setup
└── MainActivity.kt              # Entry point
```

## 📥 Installation

### Download APK
**📱 [Download APK from Google Drive](https://drive.google.com/drive/folders/1UWX-SgSvtD3C-DsS_iE5GJj5H9TYmjGl?usp=sharing)**

> Click the link above → Find `app-debug.apk` → Download → Install on your Android device

### Build from Source

1. Clone the repository:
```bash
git clone https://github.com/Tarek-Or-Rashid/noteapp.git
```

2. Open project in Android Studio

3. Sync Gradle files

4. Run the app on emulator or physical device

## 🎥 Demo Video

[Add demo video link here]

## 🔑 Key Concepts Demonstrated

- ✅ **MVVM Architecture** - Separation of concerns
- ✅ **Room Database** - Local data persistence
- ✅ **StateFlow** - Reactive state management
- ✅ **Jetpack Compose** - Modern declarative UI
- ✅ **Coroutines** - Asynchronous programming
- ✅ **Navigation Component** - Screen navigation
- ✅ **Material 3** - Latest design guidelines

## 📋 Requirements Met

### Required Features (10/10)
- ✅ Home Screen with notes list
- ✅ Add Note Screen
- ✅ Edit existing notes
- ✅ Delete notes
- ✅ Search functionality
- ✅ Room Database
- ✅ Clean UI/UX
- ✅ Kotlin
- ✅ Jetpack Compose
- ✅ MVVM + State Management

### Bonus Features (2/2)
- ✅ Favorite Notes
- ✅ Light/Dark Mode

## 👨‍💻 Developer

**Tarek Or Rashid**

- GitHub: [@Tarek-Or-Rashid](https://github.com/Tarek-Or-Rashid)



**Built with ❤️ using Kotlin & Jetpack Compose**
