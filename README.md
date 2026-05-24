# Waffle Camera

An open-source camera app for the OnePlus 12 (codename **waffle**) on Android 14+, built to expose the **full hardware capability** the Camera2 HAL gives us on custom ROMs like crDroid — features that stock OEM camera apps don't surface.

> ⚠️ **Status:** Phase 0 alpha. Currently only a CameraX preview + JPEG capture + lens flip. The roadmap below is the plan, not the present.

## Why

The OnePlus 12's hardware is genuinely flagship-tier:

| Camera | Sensor | Aperture | Notable |
|---|---|---|---|
| Main wide | Sony LYT-808, 1/1.4" | f/1.6 | OIS, 50 MP |
| Telephoto | OmniVision OV64B, 1/2" | f/2.6 | OIS, 3× optical |
| Ultrawide | Sony IMX581, 1/2" | f/2.2 | AF (macro) |
| Front | Sony IMX615, 1/2.74" | f/2.4 | 32 MP |

Camera2 on crDroid exposes `RAW`, `MANUAL_SENSOR`, `MANUAL_POST_PROCESSING`, `BURST_CAPTURE`, `LOGICAL_MULTI_CAMERA`, `DYNAMIC_RANGE_TEN_BIT`, and OEM extras (`HDRVideoMode`, `InSensorSHDRMode`, `EnableIdealRAW`). Stock AOSP camera apps barely touch any of this.

## Roadmap

- [x] **Phase 0** — Compose skeleton + CameraX preview + JPEG capture + lens flip
- [ ] **Phase 1** — Manual sensor mode (ISO / shutter / focus / WB), DNG RAW capture via Camera2 interop, physical-camera selection for UW/Tele, 4K video
- [ ] **Phase 2** — GPU preview pipeline (WYSIWYG: preview = capture), multi-frame HDR via `BURST_CAPTURE`, auto exposure bracketing
- [ ] **Phase 3** — Preview Stabilization (Android 13+), 10-bit HDR / HLG video, smooth zoom interpolation across logical cameras
- [ ] **Phase 4** — Night mode (long-exposure stack + alignment), portrait mode (MLKit segmentation), HDR+-style frame merge

## Build

```bash
./gradlew assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

Requires JDK 17, Android SDK with API 36, and a device on Android 14+.

## Contributing

Issues and PRs welcome. The project tracks ambitious goals — small focused PRs (one lens, one capture mode, one shader) are the right unit of work.

## License

Apache 2.0 — see [LICENSE](LICENSE).
