# MC Cpvp TL Tier Tagger (bot-connected)

Fabric client mod for **Minecraft 1.21.1 through 26.x** (including 1.21.1, 1.21.2, ..., 1.21.11, and 26.1 / 26.2 / 26.3 etc.).

Shows each player's **highest tier and its gamemode** above their nametag and in the tab list, e.g. `[Crystal HT1] Steve`.

The data comes straight from your Discord bot's web API
(`/api/tiertagger`), so there is no separate tiers.json to maintain.
The mod re-downloads the list every 5 minutes.

**Note on multi-version support:**  
This mod is built against 1.21.11 and declares a broad Minecraft dependency (`>=1.21.1`).  
The mixins and APIs used (`Player.getDisplayName`, `PlayerTabOverlay.getNameForDisplay`, Components, custom fonts) are stable across 1.21.x.  
For 26.x versions it should also work in most cases, but always use a matching Fabric API for your Minecraft version.  
If a future version breaks a mixin, the mod will simply fail to load (or log a warning) rather than crash the game.

## Build (GitHub does it for you)
1. Upload all these files to your GitHub repo (keep the folders).
2. Open the **Actions** tab -> "Build Mod" runs automatically.
3. Open the finished run -> **Artifacts** -> download `mccpvptiertagger-jar`.
4. Unzip it and put the `.jar` in `.minecraft/mods` together with **Fabric API** (matching your Minecraft version).

If the run fails, copy the red error text and send it back.

## Things you can change
- API address: `TierManager.java` -> `API_URL`
- Gamemode names on the tag: `Gamemodes.java`
- Tier colors: `TierColors.java`
- Tag layout: `TagBuilder.java`
- Refresh time: `TierManager.java` -> `REFRESH_INTERVAL`
- Supported Minecraft versions: `src/main/resources/fabric.mod.json` -> `depends.minecraft`

Which gamemode wins a tie is decided on the bot side (`tiertagger.js` -> `MODE_PRIORITY`).
