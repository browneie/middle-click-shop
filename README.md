# Middle Click Shop

A Minecraft 1.8.9 client mod that turns left click into middle click in shop menus, so items never stick to your cursor
while you buy. Made for [OneClient](https://polyfrost.org)'s 1.8.9 profile, which runs on
[Ornithe](https://ornithemc.net).

![Without the mod, wool sticks to the cursor. With it, items go straight to the hotbar.](screenshots/shop.gif)

## Settings

Open OneConfig (Right Shift) and find **Middle Click Shop**:

- **Item Shop**: menus with "Shop" or "Quick Buy" in the title, plus Hypixel's category pages such as Blocks and Melee.
- **Diamond Upgrades**: menus with "Upgrade" or "Trap" in the title.

Both are on by default. The mod goes by the menu's title, so it isn't tied to one server.

Shift clicks, right clicks, other menus and your own inventory are left alone.

## Install

1. Download the jar from [Releases](../../releases).
2. **OneClient:** open your 1.8.9 profile and drag the jar onto the window.
   **Other launchers:** put it in the `mods` folder of a 1.8.9 Ornithe instance with OneConfig.

## Building

Needs JDK 25 or newer.

```bash
./gradlew build
```

The jar is written to `build/libs/`.

## License

[MIT](LICENSE)
