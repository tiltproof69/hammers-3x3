# Changelog

## 2.3

Hammers got a family, a settings file and a lot of small repairs. If you come from 2.2, this is what's different:

**New**
- **The 3x3 family:** Hammers teams up with Double Axes, Spades and Spaxers 3x3! (2.3 or newer). One tab, one Enhanced Stick for every recipe, one book per shared enchantment, one preview switch, one light for Radiance. Each mod still works on its own.
- **Settings** for the 3x3, Vein Crusher and Thunderstrike with its damage, cooldown and wear, in `config/hammers-common.toml` (`.cfg` on 1.12.2).
- **Block list for the whole family:** put blocks in the tag `marvvinekk:area_blacklist` and every 3x3 tool leaves them alone. `hammers:blacklist` still works. On 1.12.2 the list is in the settings.
- **Vein Crusher** follows an ore from stone into deepslate and back (1.17.1 and up).
- An advancement tab with five steps.
- Minecraft 26.4 and 26.4.1.
- Stone hammers take blackstone too, for crafting and repairs (1.16.5 and up).

**Changed**
- The 3x3 leaves chests, barrels, furnaces, hoppers, spawners and other blocks that store things alone. The one you hit yourself still breaks.
- Our enchantments go together with Smite, Bane of Arthropods, Curse of Vanishing and all the others now, on 1.17.1 with Efficiency too. Only Molten Core and Silk Touch still refuse each other.
- Tunneler, Magnetism, Molten Core, Vein Crusher and Radiance show up at the enchanting table at normal levels, and you can fish them. On 1.20.1 Fabric the table didn't have them at all.
- Thunderstrike has one cooldown for all your hammers, so switching hammers doesn't get around it.
- Dead corals stay when they're in the 3x3.
- The Enhanced Stick has a new look and is held like a tool. On 1.12.2 it no longer stacks.

**Fixed**
- **Forge 1.18.2 to 1.20.1:** on some older Forge versions, 47.1.0 for example, the game stopped while loading or your world didn't open. Now both work.
- Holding right-click made the area preview flicker on and off. One click, one switch.
- Thunderstrike fired at players you can't hurt, and it could hit your own horse. When a claim blocks the strike, it no longer pushes the mob or sets it on fire either.
- The 3x3 sometimes went the wrong way when you turned while mining. Now it goes by the side you hit.
- On Forge up to 1.20.1, Thunderstrike sometimes aimed too low while you were riding.
- Molten Core smelted things that fell out of a chest or furnace you broke, and Magnetism grabbed items you had just thrown away.
- Netherite hammers burned in lava.
- Radiance's light held back water and lava.
- The preview hid the cracks in the block you're mining.
- Amethyst clusters gave hammers less than a pickaxe gets, and Fortune did nothing on them.
- **1.20.1 Fabric:** with Efficiency, a swing with different blocks in it was far too slow.
- **1.12.2:** hammers hit for 2 less than on every other version and couldn't be repaired with their material.
- **1.12.2 and 1.20.1 Fabric:** Seismic Shift could turn up on normal pickaxes and shovels from chests.
- **1.16.5 to 1.19.2:** our books were missing in the tools tab.
