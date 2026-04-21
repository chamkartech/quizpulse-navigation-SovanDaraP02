# Android Trivia — Exercise 05
## Navigation Component: ActionBar & Up Button

![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Jetpack Navigation](https://img.shields.io/badge/Jetpack-Navigation-6200EE?style=flat)

---

## 📋 Exercise Description

This project implements **Exercise 05 — Navigation Component: ActionBar & Up Button** using Android Jetpack Navigation.

The exercise focuses on wiring the **ActionBar** to the **NavController** so that:
- The ActionBar title **automatically updates** when navigating between fragments
- The **Up button (←)** appears on all non-start destinations
- The Up button correctly **pops the back stack** via `navController.navigateUp()`

---

## ✅ The 3 TODOs Solved

### TODO 01 — Find the NavController
```kotlin
val navController = this.findNavController(R.id.myNavHostFragment)
```

### TODO 02 — Link ActionBar to NavController
```kotlin
NavigationUI.setupActionBarWithNavController(this, navController)
```

### TODO 03 — Override onSupportNavigateUp()
```kotlin
override fun onSupportNavigateUp(): Boolean {
    val navController = findNavController(R.id.myNavHostFragment)
    return navController.navigateUp()
}
```

---

## 📱 Screens & Navigation Flow

```
TitleFragment (start — no Up button)
    ├── [Play] ──────────────→ GameFragment (← Up shown)
    │                               ├── [Correct ×3] → GameWonFragment (← Up shown)
    │                               │       ├── [Play Again] → GameFragment
    │                               │       └── [Leaderboard] → LeaderboardFragment (← Up shown)
    │                               └── [Wrong] ────→ GameOverFragment (← Up shown)
    │                                       └── [Try Again] → GameFragment
    └── [⋮ Menu → About] ───→ AboutFragment (← Up shown)
```

---

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary language |
| Jetpack Navigation | Fragment navigation & back stack |
| NavigationUI | ActionBar & Up button integration |
| Data Binding | View binding via layout tag |
| Material Components | UI styling |
| CardView | Score cards & question card |

---

## 🚀 Running the Project

### Requirements
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- Kotlin 1.9.0
- Min SDK: API 24 (Android 7.0)

### Steps
1. Clone this repository
2. Open in Android Studio: `File → Open → select this folder`
3. Wait for Gradle sync to complete
4. Run on emulator or device: `Shift + F10` or click ▶

---

## 📂 Project Structure

```
app/src/main/
├── java/com/example/android/androidtrivia/
│   ├── MainActivity.kt          ← Exercise 05 core (3 TODOs here)
│   ├── TitleFragment.kt         ← Start destination
│   ├── GameFragment.kt          ← Trivia questions
│   ├── GameWonFragment.kt       ← Victory screen
│   ├── GameOverFragment.kt      ← Failure screen
│   ├── LeaderboardFragment.kt   ← Scores
│   └── AboutFragment.kt         ← App info (via overflow menu)
└── res/
    ├── layout/                  ← XML layouts with Data Binding
    ├── navigation/nav_graph.xml ← Navigation graph
    ├── menu/overflow_menu.xml   ← ActionBar overflow menu
    ├── anim/                    ← Slide transition animations
    └── values/                  ← strings, colors, themes, dimens
```

---

## 🔑 Key Concept: Up vs Back

| | Up Button (←) | System Back |
|---|---|---|
| Location | ActionBar (top-left) | System navigation bar |
| Behavior | Navigates up the hierarchy | Navigates to previous screen |
| At start destination | Hidden | Exits app |
| Implemented via | `onSupportNavigateUp()` | Automatic |

---

*Built for Android Mobile Development — Exercise 05*
