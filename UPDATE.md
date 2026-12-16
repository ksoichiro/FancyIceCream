# Update

This document explains the process for adding support for a new Minecraft version.

## Multi-Version, Multi-Loader Structure

Each Minecraft version has its own set of modules, one per loader:

| Path | Purpose |
|------|---------|
| `props/<VERSION>.properties` | Version numbers and enabled loaders |
| `common/<VERSION>/` | Loader-independent code and assets (1.21.1 and later) |
| `forge/<VERSION>/` | Forge module |
| `fabric/<VERSION>/` | Fabric module (1.20.1 and later) |
| `neoforge/<VERSION>/` | NeoForge module (1.21.1 and later) |

`settings.gradle` includes only the modules of `-Ptarget_mc_version=<VERSION>`.
Older versions (1.16.5 - 1.21.x) share some code through `common/shared`, `fabric/base` and `neoforge/base`.
Minecraft 26.x and 1.21.11 have no shared sources, so every file lives in the version's own module.

## Adding a New Minecraft Version

Copy the modules from the closest existing version (usually the previous one) and adapt them.
The 26.x line targets Java 25 and supports Forge, Fabric and NeoForge.

### 1. Look Up Version Numbers

Pick the Forge version marked as "Recommended" when one exists, otherwise the latest.

| Value | Where to check |
|-------|----------------|
| Forge version | `https://maven.minecraftforge.net/net/minecraftforge/forge/maven-metadata.xml` (all versions) and `https://files.minecraftforge.net/net/minecraftforge/forge/promotions_slim.json` (recommended / latest) |
| NeoForge version | `https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml` |
| NeoForm version | `https://maven.neoforged.net/releases/net/neoforged/neoform/maven-metadata.xml` |
| Fabric Loader | `https://meta.fabricmc.net/v2/versions/loader` |
| Fabric API | `https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/maven-metadata.xml` (use the entry ending with `+<MC_VERSION>`) |
| Gradle version required by Fabric Loom | The `org.gradle.plugin.api-version` attribute in the Loom plugin's `.module` file on `maven.fabricmc.net` |

ParchmentMC is disabled for all versions because it breaks compilation (Direction switch expressions) in the multi-project setup, so it needs no lookup.

### 2. Create the Version Properties

Create `props/<NEW_VERSION>.properties`. Example for 26.3:

```properties
minecraft_version=26.3
java_version=25
forge_version=26.3-66.0.10
forge_major_version=66
fabric_loader_version=0.19.5
fabric_api_version=0.162.0+26.3
neoforge_version=26.3.0.76
neoform_version=26.3-1
enabled_platforms=forge,fabric,neoforge
```

Use the closest existing props file as the template, because the keys differ by version (for example, 1.16.5 has only the Forge keys).

### 3. Copy the Modules

Copy `common`, `forge`, `fabric` and `neoforge` from the previous version:

```bash
for m in common forge fabric neoforge; do
  cp -R $m/<PREVIOUS_VERSION> $m/<NEW_VERSION>
done
```

Check that the copy has no build outputs (`build/`, `run/`) before committing.

### 4. Update Mod Metadata

- `forge/<NEW_VERSION>/src/main/resources/META-INF/mods.toml`
  - `loaderVersion` and the `forge` dependency `versionRange`: the Forge major version, e.g. `"[66,)"`
  - the `minecraft` dependency `versionRange`: the new Minecraft version, e.g. `"[26.3,)"`
- `fabric/<NEW_VERSION>/src/main/resources/fabric.mod.json` and `neoforge/<NEW_VERSION>/src/main/resources/META-INF/neoforge.mods.toml` take their versions from the props file, so they usually need no change.

### 5. Register the Version

- Add the version to `supportedVersions` in `gradle/multi-version-tasks.gradle`.
- If Gradle, Fabric Loom or ModDevGradle must be bumped for the new version, update `gradle.properties` and `gradle/wrapper/gradle-wrapper.properties`, then confirm that the other versions still build (see step 7).

### 6. Fix API Changes

Build the new version and adapt the source for API changes:

```bash
./gradlew build -Ptarget_mc_version=<NEW_VERSION>
```

Tips:
- The `IceCreamStand` class has many implementations similar to `ItemFrame`. Comparing `ItemFrame` before and after the update often shows the fix.
- Check the [Forge documentation](https://docs.minecraftforge.net/en/latest/) (separated by version) and the NeoForge and Fabric docs for API changes.
- Static JSON (recipes, advancements, models) is not validated by the build. Renamed keys fail at runtime, or are silently ignored, so check them with `runServer` (step 7).
- If the build fails for a build-system reason, download the MDK for that version and compare `build.gradle` and `gradle/wrapper/gradle-wrapper.properties` with it (https://files.minecraftforge.net/net/minecraftforge/forge/).

### 7. Verify

```bash
# Server start loads advancements and recipes, so it catches static JSON errors
./gradlew :forge:runServer -Ptarget_mc_version=<NEW_VERSION>
./gradlew :fabric:runServer -Ptarget_mc_version=<NEW_VERSION>
./gradlew :neoforge:runServer -Ptarget_mc_version=<NEW_VERSION>

# Client check, for each loader
./gradlew :forge:runClient -Ptarget_mc_version=<NEW_VERSION>

# All versions still build (needed whenever shared build files changed)
./gradlew buildAll
```

In the client, verify:
- Minecraft starts properly and no mod errors are displayed
- Items are registered in the Creative Tab with icons and titles
- Items can be selected from the Creative Tab and placed/used
- Placeable and rotatable items keep their rotation after saving and reopening the world

### 8. Update Documentation

- `README.md`: the supported version table
- `CHANGELOG.md`: add an entry under `[Unreleased]`
- `CLAUDE.md`: the supported version range and the module layout
- `docs/curseforge_description.md` and `docs/modrinth_description.md`: the supported version range
- `UPDATE.md`: record any new pitfall you hit, so the next update goes smoothly

For releasing, see `RELEASE.md`.
