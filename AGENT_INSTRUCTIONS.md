This document contains instructions for autonomous coding agents. 

1. Use openjdk@17 when building
2. adhere to NASA coding standards
3. ensure that this application consumes minimal overhead
  a. prioritize stability and performance over feature-richness
4. ensure that lessons learned and regressions to be avoided are added to this document
5. preserve divergent material when merging from upstream
6. 
  a. do not pollute or deface upstream repo
  b. be considerate when submitting changes and ensure there are minimal conflicts
  c. ensure that material specific to this fork (like readme differences and identifiers) are not submitted upstream
7. theme settings that are user-facing, especially selected theme and coloured-logo state, must remain transferable independently of full backups so theme iteration does not require whole-app restore flows

8. DuoFrost must use `io.github.tufein.duofrost` for its Android identity and API.
   Preserve upstream credits and GPLv3. Keep release signing keys out of Git.
   Legacy lowercase backup schema identifiers are retained for import compatibility.
9. Capture regressions: normalize negative HSV hue; custom single-color sampling
   needs a grid; recycle aliased bitmaps once after use; close buffers on failure;
   discard capture callbacks from previous sessions. Run ScreenSamplingTest.
10. When adding settings controls, check for duplicate IDs: the layout has
    multiple ScrollViews. Run the release build and its critical lint before publishing.
11. Battery Saver limits must affect actual RGB output: Thor ignores the fourth
    brightness wire field. Preserve hues, separate stick colors, crossfades and
    capture sessions when limits change; keep power-state updates event-driven.
12. Schedule weekdays use ISO Monday=1 through Sunday=7. Overnight rules belong
    to their starting day, and legacy rules without weekdays mean every day.
    Use local calendar midnights across DST, and reject empty weekday selections.
13. Keep schedule alarm calculations zoned through to the absolute instant:
    repeated times have two offsets, skipped times have none, and the clock
    transition can change the active rule. Never schedule an instant in the past.
14. Global output-limit toggles must send only their own parameter and apply
    before animation reset paths, preserving external colors and suppressed profiles.
15. Background continuation is independent of boot auto-start. Every command
    leaving LEDs running must retain START_STICKY when recovery is enabled;
    null restart intents need a durable, validated base configuration.
16. Store wanted-running state separately from exported preferences. Persist
    explicit Stop before shutting down; onDestroy alone is not user intent.
    Never persist capture parcels/tokens or external leases for service recovery.
17. Android 14+ capture consent is single-use. Restore as specialUse and request
    fresh consent; boot must never start a mediaProjection session. Expired or
    revoked capture must not crash the lighting service or replay a saved token.
18. Keep configuration changes within the service. A stop/delayed-start sequence
    can be interrupted by activity onPause, leaving lighting stopped permanently.
    State-only UI updates must not trigger user Start/Stop callbacks.
19. Apply schedules before boot auto-start, preserve explicit Stop on updates,
    and rearm schedule alarms before attempting a potentially rejected service start.
20. Background diagnostics are bounded, user-triggered metadata only. Do not add
    polling, restart alarms or permanent wake locks to bypass system Stop/Force stop.
21. Combine global, Battery Saver and screen-off ceilings by taking the minimum,
    never multiplying limits or brightening dim sources. Keep raw zone colors for
    sleep/wake redraws. Observe Android interactive state via broadcasts and an
    initial snapshot; lid position is not equivalent to device sleep on every Thor.
22. Sleep timers use elapsed time, persist across process restoration and end on
    reboot. Their one-shot alarm only stops lighting; never start a foreground
    service from timer expiry. Cancel both timer state and alarm on explicit Stop.
23. Diagnostic frames are temporary overlays, never recovery configurations.
    Keep live raw colors beneath them, black unwritten zones on exit, and restore
    on activity stop, service shutdown or timeout. Output ceilings/mute still apply.
24. Widgets use distinct immutable PendingIntents per widget/action, no periodic
    updates, private control receivers and a declared configuration activity.
    Start capture through the visible app with fresh Android consent.
25. Behavior backups use a typed whitelist and an explicit Settings category.
    Missing Settings in legacy archives must preserve current preferences.
    Never transfer wanted-running state, mute, timers, grants or widget host IDs.
26. Dispatch an authorized initial foreground start while the activity is visible.
    Do not let onPause cancel the only pending start before recovery state exists.
27. Stop after process loss must also clear retained hardware output. Only issue
    one black frame when no service was stopped, no service is running and wanted
    state is off; never start a service or schedule retries just to clear LEDs.
28. Thor display relaunches must retain pending widget/tile/capture actions and
    the bounded retry guard. Do not replace the launch request with an empty intent.
29. Visible runtime status uses private events, not periodic polling. Register
    only for the visible activity and synchronize controls without user callbacks.
    Global adaptive/notification updates must also precede profile reset paths.

30. Preserve Version 1, original Version 2 and the separate 2.1.0 fix update in
    the public releases and CHANGELOG.md, as clarified by the user on 2026-10-05.
    On 2026-10-06 the user promoted 2.1.0 to the latest full release, superseding
    the previous pre-release designation. Keep
    implementation, build and API detail in technical.md; retain GPLv3 credits.
    On 2026-10-05 the user explicitly approved a new private release signing key
    for the regular production APK 2.1.0. Original Version 2 keeps its exact
    signed APK 1.5.1 under tag v2; do not replace it with the fix release.
    Older DuoFrost installations require a one-time backup and reinstall:
    instruct users to save a full backup outside the app before uninstalling,
    then install 2.1.0, import the backup and grant permissions again.
    Preserve the previous release archives locally. Keep the new key and its
    recovery backup private and use the same key for future release updates.
    Never alter a signed APK's manifest to change its internal version; build
    version metadata from source before signing. Public download links must
    identify the production APK, with debug builds labeled separately.
31. Audio capture owns a recorder, buffer and route listener per session. End on
    nonpositive reads instead of spinning; stop/release before joining a blocked
    reader and release even if stop fails. Old samples/routes/finish callbacks
    must not affect a replacement session. Use dual-color writes for both sticks.
32. Validate community preset schema/version before writing artwork. Bound actual
    expanded ZIP bytes, entry count and manifest size, including directory data;
    reject duplicate entries. Inspect the archive type before the full-backup
    reader so preset imports cannot bypass these bounds. Include every battery
    and CPU palette override when detecting unsaved lighting changes.
33. Custom sleep timer input must validate the original whole-number value in
    the existing supported range; never silently truncate pasted values. Invalid
    input and Cancel preserve the current timer. Use theme-aware input colors.
34. Browsing or filtering the preset library must never apply a lighting preset.
    Filtered cards retain original storage indices and require explicit selection.
    Read app-profile mode at click time; keep selected borders synchronized.
35. Preserve editor drafts, destination and search across activity recreation,
    without serializing capture grants or runtime state. Programmatic Spinner and
    slider synchronization must not mutate drafts or issue lighting commands.
    Skip already-selected Spinner callbacks and update slider models only for
    user input. Keep unconsumed widget/tile/capture requests after recreation.
36. Hide the home view from focus and accessibility while the editor is visible.
    Respect system bars, cutouts and IME insets; keep short-screen content scrollable.
    Use readable text, 48dp controls and contrasting swatch labels. Dashboard and
    editor output ceilings share the same preference and minimal update command.
37. Inflate activity_main in short landscape and portrait with LandscapeLayoutTest:
    control IDs stay unique and settings keep scroll room. Card setters run on
    every scroll frame; skip unchanged borders and backgrounds.
38. The interface refresh and landscape work prepared as 2.2.0 shipped as the
    2.3.0 pre-release (code 25), as the user decided on 2026-10-06. The stable
    line subsequently became 2.5.0 and the 2.5.1 startup fix. Preserve the
    2.1.0 signing key for compatible production updates.

39. A release version code must exceed all earlier distributed production-signed
    builds, including previews, so upgrades preserve the same app and signing key.

40. The maintainer explicitly requested MainActivity excludeFromRecents=true for
    2.3.0 on 2026-10-06. Preserve launcher reopening and existing singleTop intent
    handling. Recents exclusion must not be described as a keep-alive guarantee.

41. Private test APKs belong only on an existing draft pre-release. The cloud
    GitHub proxy may authenticate API calls without supplying working upload
    credentials; use the hosted draft-upload workflow with its repository token.
    Build the exact draft target, verify asset digests and never publish/promote
    from that workflow. Do not upload private test APKs as Actions artifacts or
    cache build outputs. Push upload-helper changes with [skip ci], then dispatch.

42. Alert windows must close when their host Activity is destroyed, including
    Thor display relaunches. A pre-show isFinishing/isDestroyed guard alone does
    not prevent an already-visible dialog from leaking. Lifecycle cleanup must
    not invoke confirmation/cancellation actions or mark the welcome as read.
    Verify recreation and teardown on Android 13 with DuoFrostAlertDialogLifecycleTest.

43. Smart Scene rules and temporary holds overlay the manual preset; only legacy
    app-profile sources may write last_preset_name. Live parameter updates must
    not restart the effect. Scene brightness caps never dim alerts, external
    overrides or the charging indicator. Manual starts never use the app-profile
    capture prompt. Since 2026-10-12 Claude maintains DuoFrost instead of Codex.
44. Keep import-staged artwork held (PresetArtworkPruner.hold/release) for the life
    of the review dialog. Do not clear the Game Scene while an undo is pending.
    Parse the undo record once per stored value, never per UI refresh.
45. DuoFrostAccessibilityService.isEnabled compares parsed ComponentNames.
    AccessibilityManagerService persists enabled_accessibility_services in short
    form (package/.services.Name) whenever it rewrites the list, so a plain string
    match on the full class name fails silently and accessibility capture never
    starts. Verify with DuoFrostAccessibilityServiceEnabledTest.

46. First-run onboarding must gate MainActivity initialization and pending
    widget/tile/capture actions until the final result, without competing
    permission prompts. Preserve existing completed installs and deferred
    safe launch flags through recreation; never save capture grants.
    Onboarding tests are temporary overlays, not saved lighting sessions.
    Stop on pause/timeout and never black out a newly started service during
    direct-test cleanup. Only user confirmation can verify physical LED output.

47. Notification pinning never disables foreground-service requirements. Apply
    its parameter during transitions, without resetting lighting. Stop and
    destruction must remove lighting/capture notifications before risky cleanup;
    late callbacks from stopped instances must not post or promote again.
    After process loss, clear only lighting-owned orphan notifications.

48. Notification visibility belongs to Android channel settings; pinning is not
    hiding. Never demote a running foreground service to hide its notification.
    Create a missing channel without starting lighting and preserve user blocks.
    Added themes need stable transferable IDs, readable text and matching menus.

49. Custom themes must validate opaque RGB colors and 4.5:1 text contrast, retain
    stable IDs in theme-only/full backups and protect damaged/future theme data.
    Theme previews and dashboard layout edits never issue lighting commands.
    Start/Stop and access to settings must remain available in every layout.
50. Automatic backups are opt-in, event-driven and coalesced off the UI thread.
    Never export the folder URI, storage grants or backup activation. Preserve
    earlier backups; remove only the newly created incomplete document on failure.
51. Scene simulation uses the real evaluators without applying results. Preserve
    app mapping / temporary-hold priority and explain live overrides separately.
    Per-preset transitions blend raw zones before output caps/mute, are bounded,
    and are cancelled before Stop, capture-consent blackouts and urgent overlays.
    Preserve transition metadata in preset edits, archives, drafts and recovery.
52. Theme picker entries and selection must use the same catalogue snapshot.
    Rebuild it before selecting a newly imported theme. Remember semantic palette
    roles across reapplication; leave LED swatches unchanged and style dynamic controls.
    Themed dialog teardown must retain caller callbacks without invoking user actions.
53. Validate full-backup preference types and expanded ZIP budgets before replacing
    categories. Reject duplicate files, count directory payloads and check cancellation
    while reading. Theme-only input is bounded to 128 KiB.
54. Playback capture requires RECORD_AUDIO as well as MediaProjection consent.
    Keep access optional, request it before starting audio capture, and handle denial
    and revocation without opening a microphone route or starting an unwanted service.
55. 2.6.0 moves to a new production key through APK Signature Scheme v3 key rotation,
    decided by the maintainer on 2026-11-28 (replacing the 2026-11-18 reinstall plan).
    A signing lineage links the new key to the 2.1.0 key, so 2.6.0 updates 2.1.0 to
    2.5.1 in place. Sign every later release with both keys and the same lineage
    (apksigner sign with --next-signer and --lineage); never delete the 2.1.0 keystore,
    the new keystore or the lineage file. Keys, passwords and the lineage stay on the
    maintainer's own machine, never in Git, a cloud session or a CI log. Verify an
    in-place update from 2.5.1 on a Thor before publishing. This supersedes the same-key
    wording in items 30 and 38 for 2.6.0 and later. Item 39 still applies to version codes.
