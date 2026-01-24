# Exam proctor ID (guided enrolment)

A guided capture screen that coaches the candidate into a good enrolment photo before saving them.

## Decisions

**Everything runs on the device.** Invigilators check each candidate against their registration photo on the way into the hall. A phone at the exam hall door should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `EnrolActivity` extends the SDK's `FaceCaptureActivity`, which shows an oval overlay, coaches the person and auto-captures when the face is acceptable. The result panel asks for a name and a candidate no., then `FaceGallery.enroll` applies the quality and duplicate checks.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.82 for matching and 0.55 for liveness are where I started.

**Queues build up fast at doors. Keep the frame gap short and show a clear pass or fail so nobody has to read the screen.**

## Setup

- **SDK:** `app/libs/` needs the FaceOnLive aar (plus the capture module for the guided screen); it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Tap *Start enrolment*, follow the oval, then fill in the name and the candidate no. on the review panel.

## Credit and related

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
