# Nostalgic Hitboxes

A lightweight Fabric mod for Minecraft 26.4. It restores a horizontal-only melee reach test for the vanilla `MeleeAttackGoal`.

## Download

Every push triggers **Actions → Build mod**. Open the latest workflow run and download its `NostalgicHitboxes-<commit>` artifact. The JAR is inside the downloaded ZIP.

## Build locally

Minecraft 26.4 requires Java 25. The project uses Fabric Loader 0.20.1, Fabric Loom 1.19.7, and Gradle 9.8.0. Install Gradle 9.8.0 and run:

```sh
gradle wrapper --gradle-version 9.8.0 --distribution-type bin
./gradlew build
```

Commit the generated `gradlew`, `gradlew.bat`, and `gradle/wrapper/gradle-wrapper.jar` if you want the wrapper checked into the repository. The Actions workflow generates the wrapper itself, then runs `./gradlew build`.

## Behavior and scope

The mixin redirects only the reach predicate called from vanilla `MeleeAttackGoal.canPerformAttack`. It does not overwrite `Mob.isWithinMeleeAttackRange`, and leaves the rest of the goal's checks intact. Ranged attack goals and custom attack implementations that do not use this vanilla melee-goal predicate are unaffected.

The horizontal test is:

`dx * dx + dz * dz < (mob.getBbWidth() * 2)^2 + target.getBbWidth()`

Y is intentionally ignored. This is the requested horizontal-only behavior, not a claim that every historical vanilla implementation used a horizontal-only distance calculation.
