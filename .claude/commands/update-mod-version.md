---
description: Update Minecraft Mod to specified version
argument-hint: <minecraft_version>
---

# Update Mod to Minecraft $ARGUMENTS

Follow the process detailed in @UPDATE.md for Minecraft version $ARGUMENTS.

## Quick Steps Summary

1. **Look up versions** - Forge, NeoForge, NeoForm, Fabric Loader and Fabric API for $ARGUMENTS (sources are listed in @UPDATE.md)
2. **Create props** - Add `props/$ARGUMENTS.properties`
3. **Copy modules** - Copy `common`, `forge`, `fabric` and `neoforge` from the previous version to `<module>/$ARGUMENTS/`
4. **Update metadata** - `loaderVersion` and dependency ranges in `forge/$ARGUMENTS/src/main/resources/META-INF/mods.toml`
5. **Register** - Add $ARGUMENTS to `supportedVersions` in @gradle/multi-version-tasks.gradle
6. **Fix API changes** - Build with `./gradlew build -Ptarget_mc_version=$ARGUMENTS` and adapt the source
7. **Verify** - `runServer` for each loader, `runClient`, then `./gradlew buildAll`
8. **Update docs** - README.md, CHANGELOG.md, CLAUDE.md, `docs/*_description.md`

For version lookup URLs, pitfalls and troubleshooting, see @UPDATE.md.
