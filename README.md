# Random Quote Generator App 📱

## 📌 Project Overview
The Random Quote Generator is an Android application developed using **Kotlin** and **Jetpack Compose**.  
The app displays inspirational quotes randomly when the application launches and allows users to generate new quotes using a button.

This project was developed as part of an **Internship Assignment** to demonstrate Android development skills, modern UI design, and state management using Jetpack Compose.

---

## 🎯 Features
- Displays a random quote on app launch
- "New Quote" button generates a different quote
- Clean and minimal UI design
- Smooth UI updates using Jetpack Compose
- Prevents consecutive duplicate quotes
- Responsive layout for different screen sizes
- Material 3 design components

---

## 🛠 Tech Stack
- **Language:** Kotlin
- **Framework:** Jetpack Compose
- **Architecture:** MVVM
- **UI Design:** Material 3
- **IDE:** Android Studio

---

## 📂 Project Structure
com.example.randomquoteapp
│
├── data
│ └── QuoteRepository.kt
├── model
│ └── Quote.kt
├── viewmodel
│ └── QuoteViewModel.kt
├── ui
│ ├── screens
│ │ └── QuoteScreen.kt
│ └── components
│ └── QuoteCard.kt
└── MainActivity.kt


---

## ⚙️ Installation & Setup

### Prerequisites
- Android Studio (Latest Stable Version)
- Android SDK (API 24 or higher)
- Kotlin support enabled

### Steps to Run the Project
1. Download or clone the project.
2. Extract the ZIP file.
3. Open **Android Studio**.
4. Select **Open Project**.
5. Navigate to the extracted folder.
6. Wait for Gradle Sync to complete.
7. Click **Run ▶** to launch the app.

---

## ▶️ How the App Works
- When the app starts, a random quote is selected from a local list.
- The quote is displayed inside a card layout.
- Clicking the **New Quote** button generates another random quote.
- UI updates automatically using Compose state management.

---

## 🧠 Implementation Details
- Quotes stored locally using a Kotlin data list.
- State managed using ViewModel and Compose state.
- UI built entirely with Jetpack Compose (no XML layouts).
- Random selection logic prevents immediate repetition.

---

## ✨ Future Enhancements
- Dark mode support
- Share quote feature
- Favorite quotes storage
- API-based quotes
- Animations and transitions

---

## 🧪 Testing
- Tested on Android Emulator and physical device.
- Verified UI recomposition and state persistence.
- No crashes during configuration changes.

---

## 👨‍💻 Author
**Bhavesh**  
Internship Project — Android Development

---

## 📄 License
This project is created for educational and internship evaluation purposes.