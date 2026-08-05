# Origins Full Moon Addon (Forge)

Forge port of the addon — same power (full moon Strength/Speed + spectral highlight
of nearby players), rebuilt against Forge's API and mappings instead of Fabric/Yarn.

## Important: Origins on Forge is an unofficial port

Origins was built for Fabric first. The Forge version
(`apace100/origins-forge` on GitHub, published on CurseForge as "Origins (Forge)")
is a community port aiming for feature parity — it's actively maintained but is
not guaranteed to expose the exact same Java API surface as Fabric on every version.
Before relying on this:
- Confirm the CurseForge project/file ID in `build.gradle`
  (`curse.maven:origins-forge-...`) matches the current version for your
  Minecraft version — these numbers change with every release.
- If compilation fails on the `io.github.apace100.apoli.power.*` imports, the
  Forge port may namespace things slightly differently. Paste the compile error
  and I'll adjust.

## What changed from the Fabric version

Forge uses **official Mojang mappings** by default, not Yarn, so method/class
names differ even though the logic is identical:

| Fabric (Yarn)              | Forge (Official)          |
|-----------------------------|----------------------------|
| `entity.getWorld()`         | `entity.level()`           |
| `StatusEffectInstance`      | `MobEffectInstance`        |
| `StatusEffects.STRENGTH`    | `MobEffects.DAMAGE_BOOST`  |
| `StatusEffects.SPEED`       | `MobEffects.MOVEMENT_SPEED`|
| `StatusEffects.GLOWING`     | `MobEffects.GLOWING`       |
| `PlayerEntity`               | `Player`                   |
| `ServerWorld`                | `ServerLevel`               |
| `Box`                        | `AABB`                      |
| `entity.addStatusEffect()`  | `entity.addEffect()`       |
| `world.getTimeOfDay()`      | `world.getDayTime()`       |
| `fabric.mod.json`           | `META-INF/mods.toml`       |
| `ModInitializer`             | `@Mod` annotation + constructor |

Also note: Forge's `MobEffects.DAMAGE_BOOST` is the actual field name for what's
displayed in-game as "Strength" — that's not a mistake, just a legacy naming
quirk in Mojang's mappings.

## Before it compiles

1. **Package/mod ID** — same as the Fabric version, `net.yourmod` / `"yourmod"`
   is a placeholder. Rename throughout.
2. **CurseMaven coordinates** — `curse.maven:origins-forge-474438:4749011` in
   `build.gradle` points at a specific file. Get the current project/file ID
   pair from the CurseForge page's "Files" tab for your Minecraft version and
   swap it in.
3. **Missing Gradle wrapper** — same as before, not included since it's
   generated/binary. Generate one from the official Forge MDK template
   (files.minecraftforge.net → MDK download for your version) and copy these
   source files on top of it — that's the most reliable way to get a working
   `gradlew` + `gradle/wrapper/` paired to the right ForgeGradle version.
4. **Minecraft/Forge version pinned to 1.20.1-47.2.20** — change in
   `build.gradle` if you're targeting a different version, and update
   `origins-forge` CurseMaven coordinates and `mappings channel` to match.

## Building

```
./gradlew build
```
Output JAR lands in `build/libs/`. Or push to GitHub — the included Actions
workflow builds it automatically.
