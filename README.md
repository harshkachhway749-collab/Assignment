## 📥 APK Download

You can download and install the APK from the link below:

👉 [Download APK](https://drive.google.com/drive/folders/1HN4WrKPCgxWkluwpV0j6c7xzww4jIXoW?usp=sharing)


# 📱 User Profile Android App

An Android application built using **Jetpack Compose** that fetches user profile data from an API and displays it in a modern, clean UI.  
The app demonstrates clean architecture, state handling, and modern Android development practices.

---

## ✨ Features

- Fetch user data from REST API
- Display user profile details (name, avatar, location)
- Social media links with clickable icons
- Profile statistics (followers, following, activity)
- Modern UI using Jetpack Compose & Material 3
- Responsive and clean design

---

## 🛠️ Tech Stack

### **Language**
- **Kotlin**

### **UI**
- Jetpack Compose
- Material 3
- Canvas (for custom curved header)
- Coil (for image loading)

### **Architecture**
- MVVM (Model–View–ViewModel)
- StateFlow
- ViewModel

### **Networking**
- Retrofit
- Gson Converter

### **Asynchronous Programming**
- Kotlin Coroutines
- Flow / StateFlow

---

## 📦 Libraries Used

```gradle
// Retrofit
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.squareup.retrofit2:converter-gson:2.11.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

// Lifecycle
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

// Jetpack Compose
implementation(platform("androidx.compose:compose-bom:2024.09.00"))
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-tooling-preview")

// Coil (Image Loading)
implementation("io.coil-kt:coil-compose:2.6.0")
