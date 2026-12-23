# Progress Demo

Keep a progress display responsive while allowing the user to pause and reset it.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/progress-demo-android-app/releases/tag/lab-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

A Handler schedules callbacks on a thread’s message queue. Here the callbacks simulate work.

```mermaid
flowchart TD
    A["Start or resume"] -->|User Input / Trigger| B["MainActivity state"]
    B -->|Validation & Processing| C["Handler on the main Looper"]
    C -->|Persistence / System Output| D["Circular and horizontal progress"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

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


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.lab.progressdemo` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/progress-demo-android-app.git
cd progress-demo-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Start, pause and record the percentage. Wait two seconds and verify it stays fixed. Resume to completion and reset to zero. Elapsed time is not a measure of download throughput.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

### Source Provenance

Reconstructed from the standalone Android APK using its Java bytecode and layout resources, with build files and manifest recreated cleanly.

Debug builds are provided for local testing and verification.
