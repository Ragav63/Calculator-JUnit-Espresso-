# Calculator-JUnit-Espresso

A robust Android calculator application developed using **Kotlin**, employing **JUnit** for unit testing and **Espresso** for UI testing. This project serves as a practical example of integrating test-driven development (TDD) principles into Android applications.

## 📱 Project Overview

This application implements a basic calculator capable of performing:

- Addition
- Subtraction
- Multiplication
- Division

The project demonstrates the application of **JUnit** for unit testing the core logic and **Espresso** for automating UI interactions and verifying user interface behaviors.

## 🛠 Technologies Used

- **Programming Language**: Kotlin
- **Build System**: Gradle
- **Unit Testing**: JUnit 5
- **UI Testing**: Espresso
- **Android Architecture**: MVVM (Model-View-ViewModel)
- **UI Components**: ConstraintLayout, Buttons, TextViews

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/Ragav63/Calculator-JUnit-Espresso.git
cd Calculator-JUnit-Espresso
```

## 2. Open the Project in Android Studio

Launch Android Studio.

Select Open an existing project.

Navigate to the cloned repository directory and open it.

## 3. Sync Project with Gradle

Click Sync Now when prompted to ensure all dependencies are resolved.

## 4. Build the Project

Select Build > Make Project or press Ctrl+F9 (Cmd+F9 on macOS).

## 🧪 Running Unit Tests

Unit tests are located in src/test/java/.

To run tests:

Right-click CalculatorTest.kt.

Select Run 'CalculatorTest'.

To run all unit tests, right-click the test folder and select Run 'All Tests'.

## 📱 Running UI Tests with Espresso

UI tests are located in src/androidTest/java/.

Connect an Android device or start an emulator.

Right-click MainActivityTest.kt.

Select Run 'MainActivityTest'.

Espresso will launch the app and run the UI interactions defined in the tests.

## 🔄 GitHub Actions for CI/CD (Optional)

Create .github/workflows/android.yml:

name: Android CI

on:
  push:
    branches:
      - main

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          java-version: '11'
          distribution: 'adoptopenjdk'
      - name: Set up Android SDK
        uses: reactivecircus/android-emulator-runner@v2
        with:
          api-level: 30
          target: google_apis
          arch: x86_64
          force-avd-creation: true
      - name: Build and test
        run: ./gradlew build connectedAndroidTest


This will automatically build and test your project on each push to main.

## 📸 Screenshots
Calculator UI

## 📚 Learning Resources

- [Espresso Basics - Android Developers](https://developer.android.com/training/testing/espresso/basics)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Android Testing Samples - GitHub](https://github.com/android/testing-samples)


## 📄 License

This project is licensed under the MIT License - see the LICENSE
 file for details.
