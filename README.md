# Riftborn KitPvP (Paper 26.3, Java 25)

## Build
Upload the project contents to GitHub and run the included GitHub Actions workflow. Download the `Riftborn` artifact and place the JAR (not the ZIP) in the server `plugins` folder, then restart.

## Player features
- `/rift` opens the player menu with your Rift, abilities, Mythic activation, weapon codex, recipes, shard withdrawal and ability toggle.
- `/riftrecipes` shows the two expensive custom crafting recipes.
- `/rift weapons` opens the weapon codex.
- `/rift mythic` activates your unlocked Mythic ability.
- `/riftbind` manages command binds. Supported triggers: `F` (swap hands), `Q` (drop), `RIGHT` (right-click), and `SHIFT` (start sneaking).
- Examples: `/riftbind set F spawn`, `/riftbind set Q home`, `/riftbind clear F`, `/riftbind list`.

A Paper plugin cannot add arbitrary client keyboard keys. The bind system therefore uses game actions that Paper can detect. A companion client mod would be required for truly custom key mappings.

## Normal Rifts
All normal Rifts are in one category with no rarity tiers. Each has two abilities, an ultimate and a passive. Rerolling chooses a different normal Rift and never grants a Mythic.

## The two exclusive Mythics
- **RIFT GOD** — powerful combat buffs and a close-range rift burst.
- **VOID APOCALYPSE** — pulls nearby enemies inward and detonates a large void blast.
Mythics are separate from normal abilities and have a long cooldown. OPs can grant one from `/riftadmin`.

## Custom weapons
- **Void Reaver** — dash and void burst.
- **Bloodfang** — blood lunge and lifesteal.
- **Stormbreaker** — lightning slam.
- **Soul Harvester** — soul damage and wither.
Right-click a weapon to activate its power. Weapon powers have a shared 8-second cooldown per player.

## Crafting
`/riftrecipes` displays both recipes:
- **Rift Reroller:** 4 Echo Shards, 4 Netherite Ingots, 1 End Crystal. Right-click to reroll your normal Rift.
- **Rift Upgrader:** 4 Netherite Blocks, 4 Echo Shards, 1 Nether Star. Right-click to upgrade to Tier II.

Both are custom tagged items, so renaming a vanilla item cannot fake them.

## Rift Tears
Every tear uses the same capture mechanic. A solo player holds the capture area; contested tears pause progress. Capturing awards a Rift Shard and drops either a custom Reroller or Upgrader.

## Menus and administration
- `/rift` — player menu, available to everyone.
- `/riftadmin` — separate OP-only admin menu for tear control, weapons, Mythic grants, crafting items and config reload.
- Existing admin subcommands remain under `/rift` for compatibility and require `riftborn.admin`.

## Notes
The HUD uses the action bar to show Rift, shards, ability cooldowns and Mythic readiness. Ability balance and tear timings can be adjusted in `plugins/Riftborn/config.yml`.


## Ultimate trigger and ritual coordinates

- Default ultimate trigger: land a Minecraft critical melee hit while crouching.
- Players can also use `/rift ult`, or bind that command to a supported action, for example `/riftbind set RIGHT rift ult`.
- `/riftbind set OFFHAND rift ult` binds the command to the off-hand swap action. A Paper plugin cannot create arbitrary client keyboard bindings; it can listen to supported Minecraft actions.
- Every weapon ritual start, milestone announcement, and completion broadcast includes the world name and exact X/Y/Z coordinates for the entire server.
- The player HUD labels the swap-hand control as **OFF HAND**; it does not display the keyboard letter.
