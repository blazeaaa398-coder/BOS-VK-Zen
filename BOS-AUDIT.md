# BOS audit: VK Zen / VK (2026-12-17)

Upstream: PerfLite/VK-Zen v1.2.4 (main f518219f), GPL-3.0, 15 patches.
VK: com.vkontakte.android, APK, supported 8.201 / 8.200 / 8.195, minSdk 26.
No newer/cleaner main-VK Morphe source found 2026-12-17 (GitHub search: only
PerfLite VK Video/Messenger/TV/RuStore siblings and hexberk VK Messenger).

Checked VK extension code (extensions/vk):
- No tracker/analytics SDK added, no advertising-ID, ANDROID_ID, IMEI, location,
  contacts, clipboard read, token/access_token reading, WebView, loadLibrary,
  Runtime.exec, DexClassLoader, or bundled native .so/.aar in the extension.
- Network only in MusicCache: downloads the track/HLS segment URLs already present
  in the VK MusicTrack object, on user download action, with a spoofed
  VKAndroidApp User-Agent; saves plain audio to public Music/VK Morphe via MediaStore.
- SharedPreferences only for own navigation/video-quality/friends settings (MODE_PRIVATE).
- Reflection is into VK's own feed/clips/navigation/music objects to filter ads/UI.
- Spoofing present upstream: VpnSpoof (network/proxy state), FirebaseSpoof
  (X-Android-Package/X-Android-Cert headers with official VK cert SHA-1),
  BuildInfo official-package check, native anti-tamper byte patches in
  libvkcore.so/libvkmedia.so (signature/integrity kill-guards; no added native code).
- Shared Morphe template library contains TextTranslator
  (translate.googleapis.com, sends text to Google) and an About/update checker
  (api.morphe.software, raw.githubusercontent.com). Neither is referenced by the
  VK patches/settings activity; translator removed, About checker left as dead
  template code (unreachable from VK patches) and noted here.
- Disable telemetry stubs MyTracker only; VK internal analytics intentionally left
  (upstream: stubbing broke badge/push sync).

BOS changes:
- REMOVED Bypass VPN detection patch + VpnSpoof extension class.
- REMOVED VPN parts of Bypass security and package checks
  (DeviceState.isVpnConnected fake, MusicVpnSnackbarManager disable).
- REMOVED TextTranslator (translate.googleapis.com).
- Default OFF: Clone app (package rename), Fix push notifications
  (Firebase package/cert spoof - enable only if cloned/re-signed push is needed),
  App icon colors, Unlock offline music downloads (plain-file downloads).
- Disable telemetry explicitly default ON.
- Gradle wrapper pinned 9.8.2 (bad distribution checksum, CI dropped upstream)
  -> 9.8.1 with the checksum used by BOS-fakh, so Actions can build.
- Version bumped 1.2.4 -> 1.2.5 for the BOS build. 14 patches remain.

Warnings:
- Patched VK violates VK ToS; account restriction/ban is a real risk, as with any
  re-signed client. Background music/offline downloads unlock paid features.
- Native anti-tamper + security patches are required for a re-signed APK not to
  crash, but they weaken VK's own integrity checks by design.
- Without Clone/Firebase-spoof defaults, install replaces official VK (same
  package, different signature: uninstall official first, data loss) and push may
  not work until Fix push notifications is enabled.
- Not device-tested.

Privacy defaults pass (2026-12-17, v1.2.6): Clone app / Fix push notifications
(Firebase cert spoof) / App icon colors / Unlock offline music downloads verified
default OFF; Disable telemetry / Disable audio ads / Hide feed+clips ads default ON.
Dead template About/update checker (api.morphe.software, raw.githubusercontent.com)
neutralized in AboutRoutes: no network request, static links only. VPN spoof and
TextTranslator already removed (verified absent).

Upstream merge 2026-12-27 (v1.3.1): PerfLite/VK-Zen v1.3.0 merged (VK 10.3,
Hide VK Donut default on). BOS removals/defaults kept, upstream release.yml
not taken, wrapper stays 9.8.1. Audit: bos-upstream-2026-12-27-vk-brave-busuu-audit.md.

Upstream merge 2027-01-01 (v1.4.1): PerfLite/VK-Zen v1.4.0 merged (VK 10.4.1
target; Privacy patch - no-read/no-typing/no-story-seen, patch default on but
all three in-app toggles default OFF, inert until enabled in VK Zen settings).
Diff audited clean: no trackers/data collection/new hosts/permissions/native;
VPN spoof and TextTranslator stay removed; risky defaults stay off, Disable
telemetry on; upstream release.yml not taken; New-Year bundle icon skipped.
Audit: bos-vk-zen-1.4.0-audit-2027-01-01.md. Not device-tested.

Upstream merge 2027-01-02 (v1.4.3): PerfLite/VK-Zen v1.4.1+v1.4.2 merged (Blur control patch - modal-blur disable and 2x blur downscale, patch default on but both in-app toggles default OFF; Skip startup splash animation patch default ON with no in-app toggle - uncheck in Manager to keep splash wait/startup haptic). VK targets unchanged (10.4.1/10.3, 8.201/8.200/8.195). Diff audited clean: no trackers/data collection/new runtime hosts/permissions/native; VPN spoof and TextTranslator stay removed; Privacy toggles stay off; risky defaults stay off, Disable telemetry on; upstream release.yml not taken; wrapper stays 9.8.1. Audit: bos-vk-zen-1.4.2-audit-2027-01-02.md. Not device-tested.
