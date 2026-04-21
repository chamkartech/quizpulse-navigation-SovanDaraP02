# Android Trivia — Exercise 08: Navigation Drawer

A complete Android Kotlin app demonstrating **Jetpack Navigation Component** with a **Navigation Drawer**, built for the Udacity Android with Kotlin course — Exercise 08.

---

## 📋 Exercise TODOs Implemented

All 6 TODOs from the exercise are complete in `MainActivity.kt`:

| TODO | Description |
|------|-------------|
| 01 | Declare `private lateinit var drawerLayout: DrawerLayout` and `appBarConfiguration: AppBarConfiguration` |
| 02 | Initialize `drawerLayout = binding.drawerLayout` |
| 03 | Pass `drawerLayout` as 3rd arg to `NavigationUI.setupActionBarWithNavController()` |
| 04 | Create `AppBarConfiguration(navController.graph, drawerLayout)` |
| 05 | Call `NavigationUI.setupWithNavController(binding.navView, navController)` |
| 06 | Return `NavigationUI.navigateUp(drawerLayout, navController)` in `onSupportNavigateUp()` |

---

## 🏗️ Project Structure

```
app/src/main/
├── java/com/example/android/navigation/
│   ├── MainActivity.kt          ← All 6 TODOs implemented here
│   ├── TitleFragment.kt
│   ├── GameFragment.kt
│   ├── GameWonFragment.kt
│   ├── GameOverFragment.kt
│   ├── RulesFragment.kt
│   └── AboutFragment.kt
└── res/
    ├── layout/
    │   ├── activity_main.xml    ← DrawerLayout root + NavigationView
    │   ├── nav_header.xml       ← Drawer header
    │   ├── fragment_title.xml
    │   ├── fragment_game.xml
    │   ├── fragment_game_won.xml
    │   ├── fragment_game_over.xml
    │   ├── fragment_rules.xml
    │   └── fragment_about.xml
    ├── navigation/
    │   └── navigation.xml       ← Nav graph with all fragments + actions
    ├── menu/
    │   └── navdrawer_menu.xml   ← Drawer menu (IDs match fragment IDs!)
    └── values/
        ├── strings.xml
        ├── colors.xml
        └── themes.xml
```

---

## ▶️ How to Run in Android Studio

### Step 1 — Open the project
1. Open **Android Studio**
2. Click **File → Open**
3. Navigate to and select the `AndroidTrivia` folder
4. Click **OK** and wait for Gradle sync to finish

### Step 2 — Run the app
**Option A — Physical device:**
- Enable Developer Options and USB Debugging on your phone
- Connect via USB
- Select your device in the toolbar dropdown
- Click the green ▶ **Run** button (or press `Shift+F10`)

**Option B — Emulator:**
- Click **Device Manager** (right sidebar or `View → Tool Windows → Device Manager`)
- Create a new Virtual Device (e.g., Pixel 6, API 34)
- Start the emulator
- Click the green ▶ **Run** button

### Step 3 — Test the Navigation Drawer
1. App opens on the **Title screen** — you should see a **☰ hamburger** icon in the ActionBar
2. Tap **☰** → the Navigation Drawer slides in showing **Rules** and **About**
3. Tap **Play!** → navigates to the Game/Quiz screen (☰ changes to **←** Up button)
4. Answer questions to reach Game Won or Game Over screens
5. From any non-title screen, tap **←** Up button to go back
6. When at Title screen, tapping **←** opens the drawer (not navigates up)

---

## 🔑 Key Concepts

### Why menu IDs must match fragment IDs
In `navdrawer_menu.xml`, each `android:id` must **exactly match** the `android:id` of the destination fragment in `navigation.xml`. NavigationUI uses this match to know which fragment to navigate to when a drawer item is tapped.

### Why `NavigationUI.navigateUp()` instead of `navController.navigateUp()`
Using `NavigationUI.navigateUp(drawerLayout, navController)` lets the NavigationUI library handle the Up button smartly — at the **start destination** it opens the drawer instead of doing nothing.

---

## 🚀 Push to GitHub

```bash
# 1. Initialize git in the project folder
cd path/to/AndroidTrivia
git init

# 2. Add all files
git add .

# 3. First commit
git commit -m "feat: implement navigation drawer with DrawerLayout and NavigationUI"

# 4. Create a new repo on GitHub (e.g. named "android-trivia-ex08")
#    Then connect and push:
git remote add origin https://github.com/YOUR_USERNAME/android-trivia-ex08.git
git branch -M main
git push -u origin main
```

---

## 📦 Dependencies Used

- `androidx.navigation:navigation-fragment-ktx:2.7.6`
- `androidx.navigation:navigation-ui-ktx:2.7.6`
- `androidx.drawerlayout:drawerlayout:1.2.0`
- `com.google.android.material:material:1.11.0`
- Data Binding (enabled via `buildFeatures { dataBinding true }`)
