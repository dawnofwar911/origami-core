# origami-core

The shared protocol and logic for **Origami** (the launcher), **Enhanced Glance** and **Enhanced Feed**,
kept in one place so the three apps can't drift apart.

## What's in it

| Path | What |
|---|---|
| `core-protocol/` | Android library `dev.dawnofwar911.core.protocol`, no dependencies. The Enhanced Glance launcher API AIDL (`dev.dawnofwar911.enhancedglance.api.IGlanceProvider` / `IGlanceListener`, launcher API v1) and the wire constants: `GlassKeys` (`dev.dawnofwar911.glass.*`), `HostKey` (`__host__` / `set_host_key`), `LauncherApi`, `GlancePost` (GLANCE_POST / GLANCE_REMOVE), `Packages`, `SigningPins`. |
| `fixtures/` | Canonical golden fixtures (glance notices, now playing match, feed ranker) every app's parity tests run against. |

Later stages add pure-logic modules (`core-glance`, `core-feed`) one at a time.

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
git -C core checkout v0.1.0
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

## Licence

Apache License 2.0, see [LICENSE](LICENSE).
