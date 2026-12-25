NeoForge 20.2 (Minecraft 1.20.2) was published for NeoGradle, without the Gradle module metadata that ModDevGradle
reads. This directory has only that metadata for 20.2.93: the list of its libraries (from the `config.json` of its
`userdev` jar and from the version file of Minecraft 1.20.2) and that `config.json`. NeoForge itself is downloaded from
its own Maven repository as for every other version.
