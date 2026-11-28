# Alpha Front View 1.1

Dedicated mod for **Minecraft Alpha 1.1.2_01** that adds a front-facing third-person view to the vanilla F5 camera cycle.

## Compilation Support

**Linux only.** Other operating systems are not supported.

## Dependencies and Compilation

Due to licensing restrictions, the Minecraft JAR cannot be redistributed with this project.

To compile the mod yourself, you must own a copy of Minecraft and obtain the original client JAR:

1. Use Minecraft launcher to download **Minecraft Alpha 1.1.2_01**.
2. Place the downloaded client JAR in the `INPUT` directory.
3. Rename it to `minecraft-a1.1.2_01-client.jar`.
4. Run the compilation script:

```bash
./compile.bash
```

## Installation

The mod requires **Risugami ModLoader 1.1 for Minecraft Alpha 1.1.2_01**.

In PrismLauncher, install ModLoader first, then add `Alpha-FrontView-1.0-PrismLauncher.zip` through **Edit Instance → Version → Add to Minecraft.jar**.

The mod must be added after ModLoader. Do not place the ZIP in the regular `mods` directory.

Press F5 to cycle between rear third-person, front third-person and first-person views.

## Scripts

- `build.bash` – Compiles the Java source and creates the PrismLauncher Jar Mod ZIP.
- `clean.bash` – Deletes the build directory.
- `compile.bash` – Runs `clean.bash` followed by `build.bash`.
