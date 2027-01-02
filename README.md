# origami-core

The shared protocol and logic for **Origami** (the launcher), **Enhanced Glance** and **Enhanced Feed**,
kept in one place so the three apps can't drift apart.

## What's in it

| Path | What |
|---|---|
| `core-protocol/` | Android library `dev.dawnofwar911.core.protocol`, no dependencies. The Enhanced Glance launcher API AIDL (`dev.dawnofwar911.enhancedglance.api.IGlanceProvider` / `IGlanceListener`, launcher API v1) and the wire constants: `GlassKeys` (`dev.dawnofwar911.glass.*`), `LauncherApi`, `GlancePost` (GLANCE_POST / GLANCE_REMOVE), `GlanceBundles` (action Bundle keys: `titleFormat`, `countdownEndsAt`, `emphasis`), `LauncherColors` (opt-in "Use launcher's colours" contract: provider authority, `getScheme` call, payload keys, change broadcast), `GlanceWide` + `GlanceHost` (glance-wide v1: wide At a Glance on an unfolded inner screen; launcher API v2 `setHostSpace`), `Packages`, `SigningPins`. |
| `fixtures/glance-wide-v1/` | JSON fixtures of the glance-wide v1 Bundles with the host's expected decisions, shared by Origami's and Enhanced Glance's tests. The contract itself: Origami's `docs/contracts/glance-wide-v1.md`. |
| `fixtures/glance-settings-v1/` | glance-settings v1 (`GlanceSettings`): Enhanced Glance's settings schema (getSettings / setSetting), Origami's getHost with `hostSettings`, and the fit / size-request cases both apps must agree on. The contract: Origami's `docs/contracts/glance-settings-v1.md`. |

`DESIGN.md` is the shared design language (colours, type, settings components, wording, motion, previews) for all three apps: read it before any UI work.

`TESTING.md` is the shared testing rule for all three apps ("Tests: edit before you add": class-named test files, one test per rule, tables for cases, delete tests with the code they test): read it before adding or changing tests.

Glance and feed logic lives in the Enhanced Glance and Enhanced Feed apps; this repo holds only the shared wire contract.

## Colours (all three apps)

Default everywhere is **System**: the system tonal palettes `android:color/system_{accent1,accent2,accent3,neutral1,neutral2}_{0,10,50,100..1000}`,
read through the Context the UI is drawn in (the Activity / window, re-read on every Configuration change, never cached from the
application context), mapped to Material roles with Lawnchair's `toComposeColorScheme` (tone t = shade 1000-10t; primary 80/20/30/90,
background = surface = neutral tone 40 re-lit to CIELAB L* 6, surfaceContainer L* 12, High 17, Highest 22, Low = neutralVariant 10,
Lowest L* 4, Bright L* 24; light theme as in that file). Each app implements this itself; the result must be identical.
`LauncherColors` is only for the apps' opt-in "Use launcher's colours" option.

## Rules

- **Versioned by tags** (`vX.Y.Z`). Apps never follow a branch.
- **Consumed as a pinned git submodule** at `core/` in each app. Bumping the pin is a normal PR with CI.
- The AIDL descriptor and transaction codes are a contract: methods are only ever added at the end
  with a new code.
- A change here lists the apps it affects, and their pin-bump PRs land together.
- Toolchain follows Origami's (AGP 9.5.3 with built-in Kotlin, JDK 21, compileSdk 37.2, minSdk 26).

## Using it in an app

```sh
git submodule add https://github.com/dawnofwar911/origami-core.git core
git -C core checkout v0.3.0
git add .gitmodules core
```

`settings.gradle`:

```groovy
include ':core-protocol'
project(':core-protocol').projectDir = new File(rootDir, 'core/core-protocol')
```

`settings.gradle.kts`:

```kotlin
include(":core-protocol")
project(":core-protocol").projectDir = file("core/core-protocol")
```

Then `implementation(project(":core-protocol"))` in the app module, and check out with submodules in
CI (`actions/checkout` with `submodules: true`). The module applies `com.android.library` without a
version, so the app's root build must have AGP on its classpath (e.g. `alias(libs.plugins.android.application) apply false`).

## Versions

- **v0.5.1**: fixtures only. `glance-wide-v1/01-tiles-next.json` marks `feed.wide.layouts[].room` as provider-computed
  (`providerComputed`): the room there is an example input; Enhanced Glance sends rooms worked out from the real
  surface size, and a provider's fixture test skips `room`. No code or wire change. Affects Enhanced Glance's tests only.
- **v0.5.0**: glass texture (`GlassKeys.VERSION` 2, `VERSION_TEXTURE`): `KEY_TEXTURE` (`"none"` / `"film"` / `"paper"`)
  and `KEY_TEXTURE_INTENSITY` (Float 0..1) in the overlay `windowAttached2` bundle, so a feed draws the launcher's grain.
  Additive, every key optional. Affects Origami (sends) and Enhanced Feed (reads).
- **v0.3.0**: glance-wide v1. `IGlanceProvider.setHostSpace(Bundle)` = code 9, `LauncherApi.VERSION` 2
  (`VERSION_HOST_SPACE`), `GlanceWide` (space, layouts, detail panel keys and limits), `GlanceHost` (Origami's
  "hosted" provider + broadcast), `fixtures/glance-wide-v1/`. Affects Origami and Enhanced Glance. Launchers that
  check a minimum version must not use `LauncherApi.VERSION` as the minimum (it is the newest).
- v0.2.1: Enhanced Glance / Feed signing pins -> release-2 keys (release-1 kept). v0.2.0: `LauncherColors`. v0.1.2: `GlanceBundles` header keys. v0.1.x: launcher API v1, glass keys, pins.

## Licence

Apache License 2.0, see [LICENSE](LICENSE).
