# 🍔 DidoFood (Android)

An Android food discovery and ordering app with a rich restaurant experience — including menus, reservations, and immersive 360°/AR content.

## ✨ Highlights

- 📍 Map-based location selection and address lookup (Google Maps + Places)
- 🍽️ Browse restaurants, categories, and featured lists
- 🧾 Order flow and reservation flow with a dedicated cart
- 🗓️ Persian calendar reservation UI
- 🔔 Notifications and in-app updates
- 🧑‍💼 User profiles with avatar upload
- 📱 SMS-based login/verification
- 🕶️ 360°/VR media viewing for restaurant previews
- 🧩 Modular codebase with a 3D engine and calendar module

## 🧩 What the app can do

| Capability | Description |
| --- | --- |
| Restaurant discovery | Featured, popular, and newest lists from API |
| Category browsing | Food/restaurant categories and filters |
| Menu browsing | Menu pages and item lists |
| Cart actions | Switch between order and reservation carts |
| Table reservation | Calendar, time slots, and guest count |
| Location picking | Map search, current location, address resolve |
| Notifications | In-app notification list and badge count |
| Profile & avatar | Edit profile + upload/crop profile image |
| SMS auth | Phone verification and code input |
| 360° media | VR/panorama viewer for restaurant previews |
| AR support | ARCore + Sceneform integration |

## 🏗️ Project Structure

- `app/` — Main Android application
- `engine/` — 3D/VR rendering utilities
- `persiancalendar/` — Persian calendar UI module

## 🛠️ Tech Stack

- Java + Android SDK (minSdk 21, targetSdk 28)
- Retrofit (API networking)
- Google Maps & Places
- ARCore + Sceneform
- Glide + Picasso
- Custom UI components (sliding panel, shimmer, carousel, etc.)

## 🚀 Getting Started

1. Open the project in Android Studio.
2. Let Gradle sync complete.
3. Run the `app` module on a device or emulator.

> Note: Some features (maps, SMS, AR) require a real device and valid API keys.

## ✅ Permissions Used

- Location (for maps and nearby results)
- Camera (avatar + AR)
- Storage (media caching)
- SMS (verification flow)
- Internet (API calls)

## 📌 Notes

- The app includes modules for 3D/VR and Persian calendar support.
- Some data in UI lists is placeholder/sample data.

---

Made for a rich food discovery experience 🍕✨
