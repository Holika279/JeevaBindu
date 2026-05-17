# Jeeva-Bindu 🩸📱
### Rapid Blood Donor Response System
*An Android application designed using GenAI to optimize healthcare emergency responses.*

---

## 📌 Executive Summary
**Jeeva-Bindu** is a mobile-based rapid response system designed to address the critical challenge of blood availability in emergency situations, specifically tailored for taluka and town-level healthcare ecosystems. 

By building a location-first, real-time localized donor network, the application connects hospitals directly with nearby eligible donors. This system eliminates unstructured communication loops (like uncoordinated WhatsApp forwards) and ensures the right donor is reached at the right time, minimizing delays within the critical "Golden Hour."

## 🚀 Core Features & Architecture

The application is structured into targeted Kotlin modules for clean, maintainable, and high-performance execution:

### 📱 1. User Interface & Key Screens (`/screens`)
* **HomeScreen.kt:** The centralized dashboard displaying active regional emergency requests and real-time status feeds.
* **DonorRegistryScreen.kt:** A simplified, rapid onboarding form capturing vital donor details (Blood Group, Age, and Location) to maintain a live availability directory.
* **EmergencyAlertScreen.kt:** A minimal-input interface allowing quick creation and broadcasting of emergency blood requests.
* **LiveTrackingScreen.kt & PriorityScoreScreen.kt:** High-visibility interfaces showing live responses and calculated urgency levels.

### ⚙️ 2. Core Logic (`JeevaLogic.kt`)
* **90-Day Eligibility Monitor:** Automatically calculates the next safe donation date based on the user's last contribution history to enforce healthcare guidelines.
* **Emergency Priority Scoring:** Dynamically classifies requests into High, Medium, and Low priorities based on blood group rarity, nearby donor density, and active response counts. High-priority cases trigger repeated, prominent visual alerts.
* **Duplicate Prevention:** Includes a one-tap **"I'm Coming"** action that syncs confirmed responses instantly, preventing crowded facilities or duplicate coordination efforts.

### 🎨 3. Design System (`/ui.theme`)
* Optimized for high-stress emergency environments with minimal navigation depth.
* Strict visual feedback mechanisms: **Red** elements represent active emergencies, while **Green** states indicate ready/available status.

---

## 🛠️ Tech Stack & Technical Implementation

* **Frontend Mobile Environment:** Android Studio (Kotlin, Jetpack Compose)
* **Authentication:** Firebase Authentication
* **Database & Live Synchronization:** Firebase Firestore (Cloud Storage)
* **Push Notifications:** Firebase Cloud Messaging (FCM) for instant regional broadcasts

### 🔄 System Architecture Flow
Donor Registration ➡️ Cloud Storage ➡️ Emergency Request ➡️ Donor Filtering (Location/Blood Group) ➡️ Priority Assignment ➡️ Push Notification ➡️ Live Response Tracking ("I'm Coming")

---

## 📂 Project Directory Structure

```text
app/
└── src/
    └── main/
        └── kotlin+java/
            └── com.jeevabindu.app/
                ├── MainActivity.kt          # Application Entry Point
                ├── JeevaLogic.kt            # Core business rules & date calculations
                ├── screens/                 # UI Feature Modules
                │   ├── DonorRegistryScreen.kt
                │   ├── EligibilityScreen.kt
                │   ├── EmergencyAlertScreen.kt
                │   ├── HomeScreen.kt
                │   ├── LiveTrackingScreen.kt
                │   └── PriorityScoreScreen.kt
                └── ui.theme/                # Global Styling & Design Tokens
                    ├── Color.kt
                    ├── Theme.kt
                    └── Type.kt
