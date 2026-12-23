# Progress Demo

Keep a progress display responsive while allowing the user to pause and reset it.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/progress-demo-android-app/releases/tag/lab-1) · [Build instructions](#build-and-install) · [Lab exercise](#lab-exercise)

## How it works

A Handler schedules callbacks on a thread’s message queue. Here the callbacks simulate work.

\`\`\`mermaid
flowchart TD
    A["Start or resume"] -->|User input| B["MainActivity state"]
    B -->|Process| C["Handler on the main Looper"]
    C -->|Render or dispatch| D["Circular and horizontal progress"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
\`\`\`

## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | \`com.lab.progressdemo\` | 24 | 36.1 | [Java](app/src/main/java) |

\`\`\`sh
git clone https://github.com/YeshwanthRajSelvaraj/progress-demo-android-app.git
cd progress-demo-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
\`\`\`

On Windows use \`gradlew.bat\` instead of \`./gradlew\`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## Lab exercise

Start, pause and record the percentage. Wait two seconds and verify it stays fixed. Resume to completion and reset to zero. Elapsed time is not a measure of download throughput.

### Evaluation

Record the Android API level, permissions, inputs, expected result and observed result. Repeat after restarting the activity. Distinguish a denied permission or unavailable sensor from a computation error. Gradle reports NO-SOURCE when a module has no unit tests.

### Source provenance

Reconstructed from the supplied Android lab APK using its Java bytecode and layout resources. Build files and manifest were recreated. Styling and implementation details can differ from the original APK.

The exercise follows the problem, implementation and evaluation format of the 24CYS284 Android Application Development mid-semester and end-semester lab materials. Debug builds are for testing.
