# AbleReady — Inclusive Disaster Management App

AbleReady is an Android application built in Kotlin for inclusive disaster management and emergency preparedness.

## Progress Log

### Prompt 1 — Project Setup
- Initialized the `AbleReady` Android Gradle project (`com.ableready.app`, `minSdk 24`, `targetSdk 34`).
- Configured Material 3 theme, color palette, and initial `MainActivity`.

### Prompt 2 — Welcome Screen
- Added the `AbleReady` vector shield logo (`ic_ableready_logo.xml`).
- Designed the welcome screen with the app logo, title, subtitle, and **Get Started** button.

### Prompt 3 — Login & Registration
- Added `LoginActivity` (`activity_login.xml`) with email/password inputs and validation.
- Added `RegisterActivity` (`activity_register.xml`) with full name, email, and password inputs.
- Wired navigation from Welcome → Login → Register.

### Prompt 4 — User Profile
- Added `ProfileActivity` (`activity_profile.xml`) with personal and medical details (Full Name, Phone Number, Blood Group, Home Address, Accessibility / Medical Notes).
- Persisted profile data locally using `SharedPreferences`.

### Prompt 5 — Emergency Accessibility Needs Assessment
- Added `AccessibilityAssessmentActivity` (`activity_accessibility_assessment.xml`) with checkboxes for mobility, hearing, vision, power-dependent medical devices, and critical daily medication.
- Added preferred emergency communication method and additional support notes, persisted locally via `SharedPreferences`.

### Prompt 6 — Personal Emergency Plan Generator
- Added `EmergencyPlanGenerator` to build a tailored emergency action checklist from profile and accessibility assessment answers.
- Added `EmergencyPlanActivity` (`activity_emergency_plan.xml`) and wired navigation from `AccessibilityAssessmentActivity`.

### Prompt 7 — Dashboard
- Added `DashboardActivity` (`activity_dashboard.xml`) displaying preparedness progress (`ProgressBar` + completion percentage), emergency information card, and quick navigation to Profile, Accessibility Assessment, and Emergency Plan.
- Wired `LoginActivity` to navigate to `DashboardActivity` on sign-in.

### Prompt 8 — Disaster Safety Guides
- Added `DisasterGuideProvider` with inclusive preparedness and response guidance for **Floods**, **Earthquakes**, **Cyclones**, and **Fires**.
- Added `DisasterGuidesActivity` (`activity_disaster_guides.xml`) and linked it from `DashboardActivity`.

### Prompt 9 — Prevention & Safety Guidelines
- Added `SafetyGuidelinesProvider` covering Home & Exit Readiness, 72-Hour Emergency Go-Bag, Communication & Alerts, and Medical & Power Backup.
- Added `SafetyGuidelinesActivity` (`activity_safety_guidelines.xml`) and linked it from `DashboardActivity`.

### Prompt 10 — Interactive Emergency Preparedness Checklist
- Added `ChecklistActivity` (`activity_checklist.xml`) with interactive checkboxes, live progress bar, `SharedPreferences` persistence, and a reset button.
- Linked `ChecklistActivity` from `DashboardActivity`.

### Prompt 11 — Step-by-Step Emergency Evacuation Instructions
- Added `EvacuationStepsProvider` with 6 numbered, inclusive evacuation steps.
- Added `EvacuationActivity` (`activity_evacuation.xml`) and linked it from `DashboardActivity`.

### Prompt 12 — Emergency Shelters & Facilities
- Added `ShelterProvider` listing accessible emergency shelters with address, accessibility features, and available facilities.
- Added `SheltersActivity` (`activity_shelters.xml`) and linked it from `DashboardActivity`.

### Prompt 13 — Emergency Contacts Management
- Added `EmergencyContactsActivity` (`activity_emergency_contacts.xml`) to add, view, and remove trusted emergency contacts, persisted via `SharedPreferences`.
- Linked `EmergencyContactsActivity` from `DashboardActivity`.

### Prompt 14 — Medical Details & Allergies
- Added `MedicalDetailsActivity` (`activity_medical_details.xml`) to save allergies, medical conditions, current medications, and primary doctor contact via `SharedPreferences`.
- Linked `MedicalDetailsActivity` from `DashboardActivity`.

### Prompt 15 — Medicine List & Expiry Tracking
- Added `MedicineListActivity` (`activity_medicine_list.xml`) to add, view, and remove emergency medications with automatic expiry status (`EXPIRED`, `Expiring soon`, or `Valid`).
- Linked `MedicineListActivity` from `DashboardActivity`.

### Prompt 16 — Emergency Supplies Checklist
- Added `SuppliesChecklistActivity` (`activity_supplies_checklist.xml`) with interactive supply checkboxes, live progress bar, `SharedPreferences` persistence, and reset support.
- Linked `SuppliesChecklistActivity` from `DashboardActivity`.

### Prompt 17 — Disability Safety Guidance
- Added `DisabilitySafetyProvider` with tailored emergency guidance for Mobility, Deaf/Hard of Hearing, Blind/Low Vision, Cognitive/Sensory, and Power-Dependent Medical needs.
- Added `DisabilitySafetyActivity` (`activity_disability_safety.xml`) and linked it from `DashboardActivity`.

### Prompt 18 — Emergency Communication Support
- Added `CommunicationSupportActivity` (`activity_communication_support.xml`) with large-text display, quick-tap emergency phrases, custom message input, and `TextToSpeech` playback.
- Linked `CommunicationSupportActivity` from `DashboardActivity`.

### Prompt 19 — Caregiver Details & Assistance
- Added `CaregiverActivity` (`activity_caregiver.xml`) to save primary caregiver name, phone, availability schedule, and assistance instructions via `SharedPreferences`.
- Linked `CaregiverActivity` from `DashboardActivity`.

### Prompt 20 — Disaster Safety Tips
- Added `SafetyTipsProvider` with Before, During, and After disaster safety tips.
- Added `SafetyTipsActivity` (`activity_safety_tips.xml`) and linked it from `DashboardActivity`.

### Prompt 21 — Disaster Awareness Quiz
- Added `QuizProvider` with 5 inclusive disaster preparedness questions.
- Added `QuizActivity` (`activity_quiz.xml`) with score tracking and restart support, linked from `DashboardActivity`.

### Prompt 22 — Preparedness Reminders
- Added `RemindersActivity` (`activity_reminders.xml`) with default readiness reminders, custom reminder creation, and `SharedPreferences` persistence.
- Linked `RemindersActivity` from `DashboardActivity`.

### Prompt 23 — Personalized Evacuation Checklist
- Added `PersonalizedEvacuationProvider` to dynamically build evacuation items from accessibility, medical, and caregiver preferences.
- Added `PersonalizedEvacuationActivity` (`activity_personalized_evacuation.xml`) and linked it from `DashboardActivity`.

### Prompt 24 — Export Personal Emergency Plan as PDF
- Added `EmergencyPlanPdfExporter` using Android `PdfDocument` and `MediaStore.Downloads` to save `AbleReady_Emergency_Plan.pdf`.
- Added **Download as PDF** button to `EmergencyPlanActivity`.

### Prompt 25 — Integration, Tests & APK Build
- Added unit tests in `AbleReadyUnitTest.kt` covering disaster guides, quiz questions, evacuation steps, shelters, and disability safety guidance.
- Added GitHub Actions workflow (`.github/workflows/android.yml`) to run `testDebugUnitTest`, build `app-debug.apk`, and upload it as an artifact.

## CI/CD Workflow (`.github/workflows/android.yml`)
Every push to `main` automatically triggers the **Android CI & APK Build** workflow:
1. Sets up **JDK 17** and **Gradle 8.4**.
2. Runs unit tests (`gradle testDebugUnitTest`).
3. Builds the debug APK (`gradle assembleDebug`).
4. Uploads `AbleReady-debug-apk` (`app/build/outputs/apk/debug/app-debug.apk`) as a downloadable artifact in the GitHub **Actions** tab.






















