# Android Trivia — Exercise 06: Navigation + Overflow Menu

## 📚 Exercise Overview

This project is based on **Exercise 06 (D11)** — migrating the overflow menu from the **deprecated** Fragment menu API to the **modern MenuProvider API** (Fragment 1.4.0+).

---

## 🧠 Concepts Demonstrated

### Phase 1 — Deprecated API (❌ Do NOT use in new code)

```kotlin
// In onCreateView():
setHasOptionsMenu(true)                         // ❌ Deprecated

// Fragment overrides:
override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) { // ❌ Deprecated
    super.onCreateOptionsMenu(menu, inflater)
    inflater.inflate(R.menu.overflow_menu, menu)
}

override fun onOptionsItemSelected(item: MenuItem): Boolean {           // ❌ Deprecated
    return NavigationUI.onNavDestinationSelected(item, view!!.findNavController())
            || super.onOptionsItemSelected(item)
}
```

### Phase 2 — Modern MenuProvider API (✅ Use this)

```kotlin
// In onViewCreated():
requireActivity().addMenuProvider(object : MenuProvider {

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(R.menu.overflow_menu, menu)
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return NavigationUI.onNavDestinationSelected(menuItem, findNavController())
                || (menuItem.itemId == android.R.id.home && findNavController().navigateUp())
    }

}, viewLifecycleOwner, Lifecycle.State.RESUMED)
```

**Key benefits of MenuProvider:**
- ✅ Lifecycle-aware — menu is auto-removed when the view is destroyed
- ✅ No memory leaks
- ✅ One `addMenuProvider()` call replaces 3 separate method overrides
- ✅ Tied to `viewLifecycleOwner`, not the Fragment lifecycle

---

## 📁 Project Structure

```
app/src/main/
├── java/com/example/androidtrivia/
│   ├── MainActivity.kt          — Single activity, sets up NavController + ActionBar
│   ├── TitleFragment.kt         ← KEY FILE: MenuProvider implementation
│   ├── GameFragment.kt          — Trivia questions with radio buttons
│   ├── GameWonFragment.kt       — Correct answer screen
│   ├── GameOverFragment.kt      — Wrong answer screen
│   └── AboutFragment.kt         — Reached via overflow menu ⋮
├── res/
│   ├── layout/
│   │   ├── activity_main.xml    — NavHostFragment container
│   │   ├── fragment_title.xml
│   │   ├── fragment_game.xml
│   │   ├── fragment_game_won.xml
│   │   ├── fragment_game_over.xml
│   │   └── fragment_about.xml
│   ├── menu/
│   │   └── overflow_menu.xml    — Menu with "About" item (id must match nav destination)
│   ├── navigation/
│   │   └── nav_graph.xml        — All destinations and actions
│   └── values/
│       ├── strings.xml
│       ├── colors.xml
│       └── themes.xml
```

---

## 🚀 How to Run

1. Open **Android Studio**
2. `File → Open` → select this `AndroidTrivia` folder
3. Wait for Gradle sync to complete
4. Click **▶ Run** (Shift+F10) or `Run → Run 'app'`
5. Choose an emulator or connected device

**Minimum SDK:** API 24 (Android 7.0)  
**Target SDK:** API 34 (Android 14)

---

## 🔄 Navigation Flow

```
TitleFragment ──[Play]──► GameFragment ──[Correct]──► GameWonFragment ──[Play Again]──► TitleFragment
     │                         │
     │                         └──[Wrong]───► GameOverFragment ──[Try Again]──► TitleFragment
     │
     └──[⋮ About]──► AboutFragment ──[← Up]──► TitleFragment
```

---

## 📝 Git Commands

```bash
git init
git add .
git commit -m "feat: ex06 overflow menu migrated to MenuProvider API"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/android-trivia-ex06.git
git push -u origin main
```
