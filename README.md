# Progress Demo

Keep a progress display responsive while allowing the user to pause and reset it.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-looper-progress-app/releases/tag/lab-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

A Handler schedules callbacks on a thread’s message queue. Here the callbacks simulate work.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        Btn["Start / Pause / Resume / Reset"]
        Ind["Circular & Linear Progress"]
    end
    subgraph Loop["Main Looper State Machine"]
        M["MainActivity State"]
        H["android.os.Handler"]
        R["Runnable Tick Callback"]
    end
    Btn --> M --> H --> R -->|postDelayed| H
    R -->|Update % & Step| Ind
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components |
| **Core APIs & Libraries** | Main-Looper Handler, Runnable State Machine, Circular & Linear ProgressIndicator |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![ProgressBarDemo annotated](docs/ProgressBarDemo-annotated.png) | ![ProgressBarDemo result](docs/ProgressBarDemo-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Progress Indicator | Displays percentage completion, status message, and step counter. |
| **2** | Progress Bar | Renders synchronized horizontal progress updated via main Looper Handler. |
| **3** | Execution Controls | Starts, pauses, resumes, or resets the Handler-driven background simulation. |


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.lab.progressdemo` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-looper-progress-app.git
cd android-looper-progress-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Start, pause and record the percentage. Wait two seconds and verify it stays fixed. Resume to completion and reset to zero. Elapsed time is not a measure of download throughput.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

### Source Provenance

Reconstructed from the standalone Android APK using its bytecode and layout resources, with Gradle build files and manifests recreated cleanly.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
