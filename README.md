# tpsontab

A server-side Forge 1.20.1 mod that:
- tracks server TPS and MSPT
- sends values to players via the Tab list footer
- keeps a Carpet-compatible text format: `TPS: x.x MSPT: y.y`

Chinese documentation: see `README_zh.md`.

## Features

- Works as a server-only mod (clients do not need to install it)
- Updates every 20 ticks (~1 second)
- Sends current TPS/MSPT immediately when a player joins
- Automatically colors values based on MSPT

## Requirements

- Minecraft: 1.20.1
- Forge: 47.4.17 (or compatible within the same major line)
- Java: 17

## Display Format

Tab footer text format:

`TPS: %.1f MSPT: %.1f`

Example:

`TPS: 20.0 MSPT: 12.3`

Compatible matching pattern:

```java
Pattern.compile("TPS: (?<tps>[0-9]+[\\.,][0-9]) MSPT: (?<mspt>[0-9]+[\\.,][0-9])")
```

## Color Rules

Value colors are selected by MSPT thresholds:

- MSPT >= 45: `RED`
- MSPT >= 35: `YELLOW`
- MSPT >= 20: `GREEN`
- MSPT >= 0: `DARK_GREEN`

Labels `TPS:` and `MSPT:` are gray.

## Build

Windows PowerShell:

```powershell
./gradlew build
```

Compile sources only:

```powershell
./gradlew compileJava
```

## Run Development Server

```powershell
./gradlew runServer
```

The first run downloads dependencies and can take a while.

## Install on Server

1. Run `./gradlew build`
2. Put the generated jar into the server `mods` folder
3. Start the Forge server

## Known Limitation

- This mod sends Tab header/footer packets. If other mods also update Tab header/footer, values may overwrite each other depending on send order.

## License

MIT
