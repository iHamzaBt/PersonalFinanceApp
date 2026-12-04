# Elevate: Personal Finance Management App

A personal finance management app built for Android, helping users track their spending, manage budgets, and reach their savings goals.

## Key Features
- Track income and expenses with categorized transactions
- Set monthly budgets per category and monitor spending against them
- Create savings goals and track progress toward them
- Visualize spending trends with interactive charts (MPAndroidChart)
- Secure app access with biometric authentication (fingerprint/face unlock)
- Smooth, modern UI with Lottie animations and Material Design

## Tech Stack
- **Language:** Java
- **IDE:** Android Studio
- **Database:** Room (local SQLite persistence)
- **Charts:** MPAndroidChart
- **UI:** Material Design + View Binding
- **Animations:** Lottie

## Coming Soon
- Cloud sync and backup
- Export reports (PDF/CSV)
- Multi-currency support
- Dark mode

---

## CI/CD Pipeline
This project uses **GitHub Actions** to automatically build, test, and check every change pushed to this repository.

### Workflow file
`.github/workflows/android-ci.yml`

### When it runs
The pipeline runs automatically on:
- Every `push` to any branch
- Every `pull_request`

### Pipeline stages

The pipeline is split into three separate jobs that run in order, each depending on the previous one finishing successfully (`needs`): **lint → test → build**.

| Step | Tool | Purpose |
|---|---|---|
| Checkout | `actions/checkout@v3` | Pulls the repository code into the runner |
| Setup JDK | `actions/setup-java@v3` | Installs Java 17 (Temurin) and enables Gradle caching |
| Lint (job: `lint`) | `./gradlew lintDebug` | Checks code quality and Android API usage issues |
| Unit Tests (job: `test`, needs `lint`) | `./gradlew testDebugUnitTest` | Runs JUnit unit tests |
| Build (job: `build`, needs `test`) | `./gradlew assembleDebug` | Builds the debug APK |
| Upload Artifact | `actions/upload-artifact@v7` | Uploads the built APK so it can be downloaded from the Actions tab |

### Testing
Unit tests are written with JUnit and cover the core data model classes (`Budget`, `Transaction`, `Goal`), verifying that their constructors and setters/getters behave correctly.

### Secrets
This workflow currently does not require any secrets, since it only builds a **debug** APK (no signing keys or server credentials are needed).

If this pipeline is extended later to build and upload a **release** APK, the following secrets would need to be added under **Settings → Secrets and variables → Actions**:
- `KEYSTORE_BASE64` — the signing keystore file, encoded in base64
- `KEYSTORE_PASSWORD` — the keystore password
- `KEY_ALIAS` — the signing key alias
- `KEY_PASSWORD` — the signing key password

No password or key is ever committed directly to the repository.

### Viewing results
All pipeline runs can be viewed under the repository's **Actions** tab: https://github.com/iHamzaBt/PersonalFinanceApp/actions

Screenshots of failed runs (with the errors found and fixed) and the final successful run are available in the [`/docs`](./docs) folder.
