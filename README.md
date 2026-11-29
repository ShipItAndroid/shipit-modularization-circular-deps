# Feature-to-feature module dependencies: the cycle and the recompile cost

One Gradle build, two module graphs for the same five-feature app
(profile, cart, checkout, orders, search):

| Flavor | Modules | Shape |
|---|---|---|
| `broken` | `:broken:profile`, `:broken:cart`, `:broken:checkout`, `:broken:orders`, `:broken:search` | Features depend on features with `api` |
| `fixed` | `:fixed:<feature>-api` + `:fixed:<feature>-impl` | Impl modules depend only on api modules with `implementation`. Only `:app` sees impls |

## What breaks

- `cart` exposes `ProfileRepository` and `Address` in its public API, so
  it must declare `api(project(":broken:profile"))`. `checkout` and
  `search` depend on cart with `api`, and `orders` on checkout, so
  every feature compiles against profile.
- `Order` lives in checkout, so orders has to depend on all of checkout.
- Profile wants to show recent orders. That needs `profile -> orders`,
  which closes the cycle `profile -> orders -> checkout -> cart -> profile`.
  Gradle refuses to build it:

  ```
  ./gradlew :app:assembleBrokenDebug -PcloseCycle
  # * What went wrong:
  # Circular dependency between the following tasks:
  # :broken:cart:bundleLibCompileToJarDebug
  # ...
  ```

  `scripts/close-cycle.sh` prints just that part of the output, for
  filming.
- Without that edge, a public API change in `:broken:profile` reruns the
  Kotlin compile task of all 6 modules.

## The fix

- Each feature gets a small `-api` module with only interfaces and
  models, and no dependencies. Implementations are `internal` in
  `-impl` modules, which expose a `create...Api()` factory and their
  Compose screens.
- `Order` moves into `orders-api`. `profile-impl` depends on
  `profile-api` and `orders-api`, so profile reads orders with no cycle.
- `:app` is the only module that sees every impl, and it wires them
  together (`app/src/fixed/java/dev/shipit/demo/FeatureHost.kt`).
- A change inside `profile-impl` reruns 2 of 10 Kotlin compile tasks.
  A change to the `ProfileApi` contract reruns 5 of 10.

## Run it

```
./gradlew assembleBrokenDebug assembleFixedDebug
```

Install `app/build/outputs/apk/broken/debug/*.apk` and
`app/build/outputs/apk/fixed/debug/*.apk`. Both have a home screen with
the five features, **Module graph**, and **Change profile code**.

- Broken: **Profile** shows "Recent orders: not available".
  **Change profile code** shows "6 of 6 modules recompile".
- Fixed: **Checkout**, then **Place order**, then **Profile** shows the
  new order count. **Change profile code** shows "2 of 10". In
  **Module graph**, tapping `:fixed:profile-api` shows "5 of 10".

The graph screens are computed in the app from a copy of the
`dependencies` blocks. Each module's compile classpath is its direct
dependencies plus whatever those re-export with `api`. The counts match
the Kotlin compile tasks Gradle actually ran in the measurements.

## Measure it

```
./gradlew generateWeight -PfilesPerModule=150   # same synthetic code in both graphs
./gradlew editProbe -Pprobe=broken-abi           # rename a public member
time ./gradlew :app:assembleBrokenDebug --console=plain
./gradlew editProbe -Pprobe=fixed-impl-abi
time ./gradlew :app:assembleFixedDebug --console=plain
./gradlew editProbe -Pprobe=fixed-api-abi
time ./gradlew :app:assembleFixedDebug --console=plain
./gradlew editProbe -Pprobe=reset
```

To time full-module recompiles instead of incremental ones, add
`-Pkotlin.incremental=false` to every build in the series.

Results on this Mac (medians of 5 runs after 1 warmup, see
`measurements.json` for raw values and method):

| Change | Incremental on | Incremental off | Kotlin compile tasks run |
|---|---|---|---|
| broken: profile API | 1.150 s | 5.632 s | 6 of 6 |
| fixed: profile-impl | 0.848 s | 1.865 s | 2 of 10 |
| fixed: profile-api contract | 0.953 s | 2.355 s | 5 of 10 |

Read these honestly. With incremental compilation on (the default), the
gap is within run-to-run noise at this project size. Kotlin's
incremental compiler recompiles only the classes affected by a changed
member. The big gap appears when each rerun task compiles its whole
module. Body-only changes recompiled only `:broken:profile`, even in
the broken graph.

## Sources

- Common modularization patterns (low coupling, dependency inversion,
  cyclic dependencies): https://developer.android.com/topic/modularization/patterns
- `implementation` vs `api` and recompilation:
  https://developer.android.com/build/dependencies
- Kotlin incremental compilation and `kotlin.incremental`:
  https://kotlinlang.org/docs/gradle-compilation-and-caches.html
