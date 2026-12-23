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

