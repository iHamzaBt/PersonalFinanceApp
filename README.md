**Elevate: Personal Finance Management App**


Key Features:

Smart Transaction Tracking: Log your Income, Expenses, and Investments with ease.

Dynamic Budgeting: Set an Overall Monthly Limit.

Set Category-Specific Limits (Food, Transport, Bills, etc.).

Smart Logic: Investments and Goals are excluded from your consumption budget to give you an accurate view of your spending.

Goal Management: Create and track savings goals with a visual progress bar.

Visual Analytics: View your balance trends over time using interactive Line Charts.

Instant Notifications: Receive alerts when you exceed your budget limits. Alerts are saved in a dedicated history log.

Security: Keep your information safe with a Fingerprint (Biometric) Lock.

----------------------------------------

Language: Java

Platform: Android Studio

Database: Room Database.

Charts: MPAndroidChart library

Material Design components with View Binding.

Animations: Lottie Android (Airbnb) - for high-quality, lightweight animations.

-----------------------------------------

Dark Mode, Multi-Currency, App Currency Change, and Export/Share are Coming Soon...


## CI/CD Pipeline

This project uses **GitHub Actions** to automatically build, test, and check every change pushed to this repository.

### Workflow file
`.github/workflows/android-ci.yml`

### When it runs
The pipeline runs automatically on:
- Every `push` to any branch
- Every `pull_request`

### Pipeline stages

| Step | Tool | Purpose |
|---|---|---|
| Checkout | `actions/checkout@v3` | Pulls the repository code into the runner |
| Setup JDK | `actions/setup-java@v3` | Installs Java 17 (Temurin) and enables Gradle caching |
| Lint | `./gradlew lintDebug` | Checks code quality and Android API usage issues |
| Unit Tests | `./gradlew testDebugUnitTest` | Runs JUnit unit tests |
| Build | `./gradlew assembleDebug` | Builds the debug APK |
| Upload Artifact | `actions/upload-artifact@v7` | Uploads the built APK so it can be downloaded from the Actions tab |

### Secrets
This workflow currently does not require any secrets, since it only builds a **debug** APK (no signing keys or server credentials are needed).

If this pipeline is extended later to build and upload a **release** APK, the following secrets would need to be added under **Settings → Secrets and variables → Actions**:
- `KEYSTORE_BASE64` — the signing keystore file, encoded in base64
- `KEYSTORE_PASSWORD` — the keystore password
- `KEY_ALIAS` — the signing key alias
- `KEY_PASSWORD` — the signing key password

No password or key is ever committed directly to the repository.

### Viewing results
All pipeline runs can be viewed under the repository's **Actions** tab:
https://github.com/iHamzaBt/PersonalFinanceApp/actions

Screenshots of failed runs (with the errors found and fixed) and the final successful run are available in the [`/docs`](./docs) folder.
