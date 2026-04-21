# Day 11 — Android Navigation: App Bar, Drawer & Fragments

**Course:** Android Mobile Application Development – Kotlin  
**Academy:** STEP IT Academy  
**Topic:** Day 11 · Phase 2 — Navigation Component

---

## 📱 App Overview

A complete Android navigation demo app built with the official **Navigation Component**.  
Implements everything taught in Day 11 theory:

| Component | Implementation |
|-----------|---------------|
| Single Activity | `MainActivity` hosts all fragments |
| Navigation Drawer (☰) | `DrawerLayout` + `NavigationView` with header |
| App Bar / Toolbar | `MaterialToolbar` + `setSupportActionBar()` |
| Overflow Menu (⋮) | `addMenuProvider()` — modern API (no deprecated `setHasOptionsMenu`) |
| NavHostFragment | `FragmentContainerView` in `activity_main.xml` |
| Nav Graph | `res/navigation/nav_graph.xml` with 4 destinations |
| 4 Fragments | Home, Search, Profile, Settings |
| View Binding | Null-safe pattern (`_binding = null` in `onDestroyView`) |
| Back Stack | Managed automatically by `NavController` |
| AppBarConfiguration | Top-level destinations declared; ☰ shown, ← shown for nested |

---

## 🗂 Project Structure

```
app/src/main/
├── java/com/example/d11navapp/
│   ├── MainActivity.kt          — Single Activity, sets up toolbar + drawer + navController
│   ├── HomeFragment.kt          — Start destination, buttons to navigate
│   ├── SearchFragment.kt        — Search input with result display
│   ├── ProfileFragment.kt       — Profile card with edit dialog
│   └── SettingsFragment.kt      — Switches: Dark Mode, Notifications
├── res/
│   ├── layout/
│   │   ├── activity_main.xml    — DrawerLayout > CoordinatorLayout > Toolbar + NavHostFragment + NavigationView
│   │   ├── nav_header.xml       — Drawer header with avatar + name + email
│   │   ├── fragment_home.xml
│   │   ├── fragment_search.xml
│   │   ├── fragment_profile.xml
│   │   └── fragment_settings.xml
│   ├── menu/
│   │   ├── drawer_menu.xml      — IDs match NavGraph destination IDs exactly
│   │   └── overflow_menu.xml    — showAsAction="never" items
│   ├── navigation/
│   │   └── nav_graph.xml        — 4 fragments, actions with slide animations
│   └── anim/                    — slide_in/out_left/right transitions
```

---

## 🚀 How to Run

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- JDK 8+

### Steps

1. **Clone the repository:**
   ```bash
   git clone https://github.com/YOUR_USERNAME/D11NavApp.git
   ```

2. **Open in Android Studio:**
   - File → Open → select the `D11NavApp` folder

3. **Set your SDK path:**
   - Edit `local.properties`:
     ```
     sdk.dir=/Users/yourname/Library/Android/sdk   # macOS
     sdk.dir=C\:\\Users\\yourname\\AppData\\Local\\Android\\Sdk  # Windows
     ```

4. **Sync Gradle:**
   - Click **"Sync Now"** in the yellow banner, or
   - Run: `./gradlew :app:dependencies`

5. **Run the app:**
   - Connect a device or start an emulator (API 24+)
   - Press **▶ Run** or use: `./gradlew installDebug`

---

## 🧪 What to Test

- [ ] Open the **Navigation Drawer** by tapping ☰ or swiping from the left
- [ ] Navigate to all 4 screens via the drawer
- [ ] Navigate from Home using the **3 colored buttons**
- [ ] Tap **⋮ overflow menu** — try Refresh, Share, Help, About
- [ ] Press **← back arrow** — verify it goes back in the stack
- [ ] On Search screen: type a query and tap **Search**
- [ ] On Profile screen: tap **Edit Profile** — a dialog appears
- [ ] On Settings screen: toggle **Dark Mode** and **Notifications**

---

## 📦 Dependencies

```kotlin
// Navigation Component
implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

// Material Components
implementation("com.google.android.material:material:1.12.0")

// DrawerLayout
implementation("androidx.drawerlayout:drawerlayout:1.2.0")
```

---

## ✅ Best Practices Applied

- ✓ `FragmentContainerView` used as NavHost (not deprecated `<fragment>`)
- ✓ View Binding nulled in `onDestroyView()` on every fragment
- ✓ `viewLifecycleOwner` used with `addMenuProvider()`
- ✓ Drawer menu IDs match NavGraph destination IDs exactly
- ✓ `AppBarConfiguration` declares all top-level destinations
- ✓ `onSupportNavigateUp()` overridden in MainActivity
- ✓ `app:defaultNavHost="true"` set on NavHostFragment
