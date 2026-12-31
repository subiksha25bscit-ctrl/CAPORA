# CAPORA — Legal Awareness & Law Quiz

CAPORA is a modern Android mobile application built with **Kotlin**, **Jetpack Compose**, and **Material 3** focused on Indian legal awareness and interactive law quizzes.

## Screens & Features

- **Splash Screen**: Animated Midnight Navy & Antique Gold branding screen with CAPORA emblem and tagline.
- **Welcome Screen**: Explains the purpose of CAPORA with feature highlights and a **Get Started** button.
- **Login & Registration Pages**: Email/password authentication forms with visibility toggles, validation, and Guest mode.
- **Home Dashboard**: User profile summary, live **Your Progress** tracking bar, **Law Quiz**, **Legal Awareness**, horizontal **Categories**, and **Learning Materials**.
- **Legal Awareness Section**: Simple-English guides covering:
  - The Indian Constitution
  - Fundamental Rights (Articles 12–35)
  - Fundamental Duties (Article 51A)
  - Women's Rights & Protections
  - Child Rights & Protection
  - Consumer Rights & Protection (Helpline 1915)
  - Cyber Crime & Online Safety (Helpline 1930)
  - Workplace & Labor Rights
  - Traffic & Road Safety Laws
  - Right to Information (RTI)
- **Law Quiz Categories**: Filterable quizzes for *Indian Constitution*, *Fundamental Rights*, *Women Rights*, *Child Rights*, *Consumer Rights*, *Cyber Safety*, or *All Categories*.
- **Interactive Multiple-Choice Quiz**: 4 options per question, optional **30s countdown timer**, automatic score calculation, instant feedback, and explanations.
- **Quiz Result Page**: Displays **Total**, **Correct**, **Incorrect**, and **Score (%)** with retake and home actions.
- **User Profile Page**: Shows user details, cumulative learning progress, and quiz history.

## Unit Tests

Run `QuizViewModelTest` in Android Studio (`app/src/test/java/com/capora/app/QuizViewModelTest.kt`) to verify category filtering, score calculation, timer timeout handling, and progress tracking.

## Generating the Release APK

1. Open `c:\keylogger\CAPORA` in **Android Studio**.
2. Wait for **Gradle Sync** to finish (requires **JDK 17** and **Android SDK 35**).
3. Go to **Build → Generate Signed Bundle / APK...**
4. Select **APK**, choose or create a keystore, select the **release** build variant, and click **Create**.
5. For a quick debug APK instead, click **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
   - Output path: `app/build/outputs/apk/debug/app-debug.apk` (or `release/app-release.apk` for release builds).
