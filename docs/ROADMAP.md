# DuoFrost roadmap

Status on 2026-11-28. This plan describes what the repository shows today, what is
verified, and what still needs a physical AYN Thor. It contains no release dates.
The maintainer's decisions are recorded first, with what each one means for the work.

## Where things stand

| Item | State |
| --- | --- |
| Latest public release | [2.5.1](https://github.com/Tufein/DuoFrost/releases/tag/v2.5.1), published 2026-10-15. Startup dialog fix for the AYN Thor |
| `main` | 2.6.0-alpha.4, versionCode 33. A draft test build, not a public release |
| 2.6.0 stable | [PR #19](https://github.com/Tufein/DuoFrost/pull/19), versionCode 34. Open and not merged. Needs the changes in decision 1, then the Thor checks |
| Dependabot | PRs #9 to #18 are open. #12 and #18 fail CI as they are (decision 4) |
| Merged 2026-11-28 | [PR #20](https://github.com/Tufein/DuoFrost/pull/20) (`.mailmap`) and [PR #21](https://github.com/Tufein/DuoFrost/pull/21) (OpenCode instructions) |
| Roadmap release | Tag `roadmap-2026-11-28` points at this roadmap on `main` |
| Screen readout (v3) | Design note in [docs/screen-readout-v3.md](screen-readout-v3.md). The `ScreenReadoutProbe` experiment is merged (PR #7). The probe result from the Thor is not recorded yet |

## Decisions

Decided by the maintainer on 2026-11-28. Each one says what it means for the work.

1. **Signing key for 2.6.0: key rotation, no reinstall.** 2.6.0 will be signed with a new
   key that is linked to the existing release key by a rotation lineage (`apksigner rotate`).
   Users of 2.5.1 and earlier can then update in place, without a backup and reinstall.
   This changes the current plan in PR #19, so the following must follow:
   - PR #19 must describe an in-place update in `docs/2.6.0.md`, the README and the CHANGELOG.
   - Rules 30 and 39 in [AGENT_INSTRUCTIONS.md](../AGENT_INSTRUCTIONS.md) need a new rule
     for 2.6.0 onwards. PR #19 also adds item 55, which describes the reinstall path.
   - The Thor must show an in-place update from 2.5.1 to the rotated 2.6.0 APK.
   - The existing release keystore is never deleted. Its password and the new key stay on
     the maintainer's machine, outside Git and the cloud.

2. **Pre-release policy: changed.** Pre-releases may be published, clearly marked as
   pre-releases. Stable releases stay the default download. Private test APKs stay on draft
   releases (rule 41). The policy text in [roadmap-2.5.0.md](roadmap-2.5.0.md) is updated to
   match. The existing `v2.6.0-alpha.4-main` pre-release stays published.

3. **PR #20 and PR #21: merged.** `.mailmap` only changes how Git shows author names.
   `AGENTS.md` is an overview that points to `AGENT_INSTRUCTIONS.md` and does not repeat its
   rules. Its version line (`2.6.0-alpha.4 / 33`) goes stale with every release, so update it
   or remove it at release time.

4. **Dependabot #12 and #18: they must be merged together.** On their own, both fail CI:
   - #12 (Android Gradle Plugin 9.5.2) needs Gradle 9.6.0 or newer. `main` uses 8.13.
   - #18 (Gradle 9.9.1) breaks the Android Gradle Plugin 8.13.2 on `main`, which uses
     Gradle internal APIs that Gradle 9.6.0 removed.

   Together they form one toolchain change. CI runs only the unit tests and the debug
   build, so the release build and lint still have to run on the maintainer's machine.

## Next steps

### 1. Ship 2.6.0 (maintainer, on a local machine)

- Create the rotated signing setup from decision 1. Check the exact flags with
  `apksigner rotate --help` and `apksigner sign --help` before running them.
- Update PR #19 for the in-place update path (decision 1), then run the unit tests,
  `assembleRelease` and `lintRelease` with JDK 17.
- Test on an AYN Thor: an in-place update from 2.5.1, backup export and import, the theme
  editor, preset transitions, the scene simulator, the onboarding LED checks and the screen
  readout test. Record the firmware and each check that was actually run in `docs/2.6.0.md`,
  replacing the placeholder.
- Merge PR #19. Create the draft release, upload the APK and checksums, verify the digests,
  then publish the stable release.

### 2. Keep the PR queue small

- Dependabot #12 and #18 follow decision 4.
- Review the remaining Dependabot PRs one at a time: the GitHub Actions bumps (#9 to #11,
  #13, #14) and the androidx bumps (#15 to #17). Merge each only after its own CI is green.

### 3. Screen readout v3 (gated by measurements)

Done so far:

- The design note and the feasibility plan in `docs/screen-readout-v3.md`.
- Thor measurements from 2026-11-03 over ADB. A full-frame `screencap` takes about
  0.11 s and produces about 5.3 MB, so whole frames are too heavy for 60 fps.
- The one-tap `ScreenReadoutProbe` in the app.

Still open:

- Which user `PServerBinder` runs commands as, and whether its output can reach the app.
  The probe reports this on the Thor. Record the result in `docs/screen-readout-v3.md`
  before any code depends on it.

Work that is safe to build now, without a privileged source:

- Extract a `ColorSource` interface from `ScreenAnalyzer`. Existing behaviour and unit
  tests stay unchanged (plan step 1).
- Adaptive frame rate for the MediaProjection source. Pause while the screen is off or
  static (plan step 3). Measure battery per profile before and after. This needs the
  device.

Gate: no privileged source (`PServerBinder` or Shizuku) until the probe result and a
measured saving are recorded. Shizuku stays opt-in, and MediaProjection stays the
default and fallback, as the maintainer decided on 2026-10-12.

### 4. Ideas not yet scheduled

[roadmap-2.5.0.md](roadmap-2.5.0.md) lists ideas that are not scheduled: general scene
transitions, Palette Studio, preset playlists, quick scene actions, scene packs,
different effects per stick, audio and ambient extensions, adaptive performance and
notification lighting. Each needs a design note and a measured gate before any code.

## Maintenance

- **CI:** the `Android checks` workflow runs the unit tests and the debug build on every
  push and pull request. The release build and critical lint are not in CI. The
  maintainer runs them locally (rule 10).
- **Device-only behaviour:** LED output on each stick, notifications, Android 13 and 14+
  capture consent, and OEM lifecycle limits. Unit tests cannot prove these. Each PR says
  which checks ran and on which device.
- **Regression rules:** each regression gets a rule in `AGENT_INSTRUCTIONS.md` and a test
  where possible.
- **Documentation:** `CHANGELOG.md` for every version, `technical.md` for implementation
  detail, and `docs/` for release notes and designs. `AGENTS.md` carries a version line
  that must be updated or removed at each release.
- **Licence and credits:** keep `LICENSE`, `CREDITS.md` and the BiFrost attribution.
  Keep the Git history intact and do not rewrite it.
- **Upstream:** fork-specific identifiers (`io.github.tufein.duofrost`) stay out of
  upstream submissions (rule 6c).

## Release process

1. Set `versionName` and `versionCode` in source before signing. The version code must
   exceed every earlier production-signed build (rules 30 and 39, with decision 1 applied).
2. Merge through a pull request with CI green.
3. Build, sign and test on a device (see step 1 above).
4. Create a draft release, upload the signed APK and checksums, and verify the digests.
5. Stable releases are the default. Pre-releases are allowed when marked as pre-releases
   (decision 2). Private test builds stay on draft releases.
6. Keep earlier release archives. A published APK is never replaced; a fix gets a new
   version.

## Not verified yet

- LED output on the Thor for every stick mode, and the Battery Saver ceiling.
- Notification visibility under Android channel settings.
- Audio capture permission flows on Android 13 and 14+.
- Automatic backup folders on real storage providers.
- The privilege route for screen readout (`PServerBinder` user, Shizuku).
- An in-place update from 2.5.1 to a rotated 2.6.0 APK (decision 1).

## Not promised

No release dates. The scope changes only when the maintainer decides.
