# Exercise 04 — Navigation Back Stack & `popUpTo`

> Android Navigation Component · Back Stack Management · `popUpTo` / `popUpToInclusive`

---

## 📖 What This Exercise Demonstrates

This app is a working Android implementation of the **Navigation Back Stack & popUpTo** concept illustrated in `ex_04_navigation_backstack_popupto.html`.

It shows **why** and **how** `popUpTo` keeps the back stack clean in a trivia game flow.

### The Problem (without `popUpTo`)

```
Title → Game → GameOver
                  ↑
         Press Back → returns to Game ❌
         (game is already over — this is a bug!)
```

### The Solution (with `popUpTo`)

```xml
<action
    app:destination="@id/gameOverFragment"
    app:popUpTo="@id/gameFragment"
    app:popUpToInclusive="true"/>
```

```
Title → GameOver   (GameFragment was POPPED before push)
           ↑
  Press Back → returns to Title ✅  Clean!
```

---

## 🗺️ Navigation Graph

```
TitleFragment
    │
    │  action_title_to_game (standard push)
    ▼
GameFragment ──────────────────────────────────────────────┐
    │  action_game_to_gameOver                              │
    │  popUpTo="gameFragment" inclusive=true                │ action_game_to_gameWon
    ▼                                                       │ popUpTo="gameFragment" inclusive=true
GameOverFragment                                            ▼
    │  action_gameOver_to_game                         GameWonFragment
    │  popUpTo="titleFragment" inclusive=false              │  action_gameWon_to_game
    └──────────────────────────────────────────────────────┘   popUpTo="titleFragment" inclusive=false
```

### Back Stack States

| Scenario | Back Stack |
|---|---|
| App opens | `[Title]` |
| Press Play | `[Title, Game]` |
| Win/Lose (**with** popUpTo) | `[Title, GameOver]` or `[Title, GameWon]` |
| Try Again / Play Again | `[Title, Game]` (fresh) |
| Press Back from result | `[Title]` |

---

## 📂 Project Structure

```
app/src/main/
├── java/com/example/navbackstack/
│   ├── MainActivity.kt                  # Hosts NavHostFragment + toolbar back-stack debug
│   ├── fragments/
│   │   ├── TitleFragment.kt             # Start destination — standard push to Game
│   │   ├── GameFragment.kt              # Quiz screen — popUpTo on Win/Lose
│   │   ├── GameOverFragment.kt          # Result screen — popUpTo on Try Again
│   │   └── GameWonFragment.kt           # Result screen — popUpTo on Play Again
│   └── viewmodel/
│       └── GameViewModel.kt             # Shared state: questions, score, lives
├── res/
│   ├── navigation/nav_graph.xml         ⭐ THE KEY FILE — all popUpTo actions here
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── fragment_title.xml
│   │   ├── fragment_game.xml
│   │   ├── fragment_game_over.xml
│   │   └── fragment_game_won.xml
│   └── values/
│       ├── colors.xml
│       ├── strings.xml
│       └── themes.xml
```

---

## 🚀 How to Open & Run in Android Studio

### Step 1 — Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
cd YOUR_REPO_NAME
```

### Step 2 — Open in Android Studio
1. Launch **Android Studio** (Hedgehog 2023.1.1 or newer recommended)
2. Click **File → Open**
3. Select the `NavBackstack` folder (the one containing `settings.gradle`)
4. Wait for Gradle sync to finish (may take 1–2 minutes first time)

### Step 3 — Run the app
```
Run → Run 'app'   (Shift+F10 / ▶ button)
```
- Select an emulator (**API 24+**) or a connected device
- The app will build and launch automatically

### Step 4 — Verify the back stack behavior
1. **Press Play** → GameFragment pushed  
   Toolbar subtitle shows: `Stack: nav_graph → TitleFragment → GameFragment`
2. **Answer all questions (win or lose)**  
   Notice `GameFragment` is **gone** from the subtitle — `popUpTo` worked!
3. **Press device Back** → goes straight to **Title**, not back to the dead game ✅
4. **Press Try Again / Play Again** → fresh `GameFragment`, stack stays `[Title, Game]`

---

## 🔑 Key Files to Study

### 1. `res/navigation/nav_graph.xml` ⭐
The most important file. Look at each `<action>` and its `popUpTo` attributes:

```xml
<!-- Game → GameOver: removes GameFragment first -->
<action
    android:id="@+id/action_game_to_gameOver"
    app:destination="@id/gameOverFragment"
    app:popUpTo="@id/gameFragment"
    app:popUpToInclusive="true"/>

<!-- GameOver → Game: keeps Title, removes everything above -->
<action
    android:id="@+id/action_gameOver_to_game"
    app:destination="@id/gameFragment"
    app:popUpTo="@id/titleFragment"
    app:popUpToInclusive="false"/>
```

### 2. `GameFragment.kt`
```kotlin
// ✅ Correct — popUpTo defined in nav_graph, just call navigate()
findNavController().navigate(R.id.action_game_to_gameOver)
```

### 3. `GameViewModel.kt`
Shared ViewModel (scoped to Activity) holds: questions, score, lives, current index.

---

## 🧪 Test Checklist (for your professor)

| Test | Expected Result | Pass? |
|---|---|---|
| Open app | TitleFragment shown | ☐ |
| Press Play | GameFragment shown, toolbar shows stack | ☐ |
| Answer all questions — Lose | GameOverFragment shown, Game NOT in stack | ☐ |
| Press Back from GameOver | TitleFragment (not GameFragment!) | ☐ |
| Answer all questions — Win | GameWonFragment shown, Game NOT in stack | ☐ |
| Press Back from GameWon | TitleFragment | ☐ |
| Press Try Again | Fresh GameFragment, score reset | ☐ |
| Press Play Again | Fresh GameFragment, score reset | ☐ |
| Play 3 rounds (Try Again twice) | Stack never grows beyond `[Title, Game]` | ☐ |

---

## 📚 Concepts Covered

| Concept | Where |
|---|---|
| `NavHostFragment` | `activity_main.xml`, `MainActivity.kt` |
| `NavController.navigate(actionId)` | All fragments |
| `popUpTo` + `popUpToInclusive="true"` | `nav_graph.xml` game→result actions |
| `popUpTo` + `popUpToInclusive="false"` | `nav_graph.xml` result→game actions |
| Shared `ViewModel` across fragments | `GameViewModel.kt` + `activityViewModels()` |
| View Binding | All fragments |
| `AppBarConfiguration` | `MainActivity.kt` |

---

## 🛠️ Dependencies

```gradle
// Navigation Component
androidx.navigation:navigation-fragment-ktx:2.7.6
androidx.navigation:navigation-ui-ktx:2.7.6

// ViewModel + LiveData
androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0
androidx.lifecycle:lifecycle-livedata-ktx:2.7.0
```

---

## 💡 Understanding `popUpToInclusive`

```
inclusive = true
    → The destination named in popUpTo IS removed
    → Use when: you want to remove the game screen itself

inclusive = false  
    → The destination named in popUpTo is KEPT (not removed)
    → Use when: you want Title to stay as the bottom of the stack
```

```
Before: [Title | Game | GameOver]  ← pressing Try Again
                                       popUpTo="titleFragment" inclusive=false
After:  [Title | Game(new)]        ← Title kept, GameOver+nothing above removed
```
