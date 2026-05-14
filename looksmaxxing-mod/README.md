# Looksmaxxing Mod for Minecraft 1.20+

A satirical Fabric mod about the internet looksmaxxing trend.

## Features

- **Hammer of Doom**: Craft a special hammer to ascend through cosmetic tiers
- **Tier System**: Progress from Sub-3 → Sub-5 → LTN → LMTN → MTN → HTN → Chad
- **Status Effects**: Each tier grants increasingly powerful buffs (Strength, Speed, Resistance, Haste)
- **Asymmetry Effects**: 15% chance the hammer causes temporary debuffs requiring "cosmetic surgery"
- **Looks Coins**: Cosmetic currency (framework ready for expansion)

## Installation

1. Make sure you have Fabric and Fabric API 1.20.1 installed
2. Place the compiled `.jar` file in your `mods` folder
3. Launch Minecraft with the Fabric profile

## How to Use

1. **Craft the Hammer of Doom**:
   - Pattern:
     ```
     DDD (Diamond, Diamond, Diamond)
     DSS (Diamond, Stick, Stick)
      S  (Stick)
     ```

2. **Use in Creative Mode**: Right-click with the hammer to progress to the next tier
   - Each use upgrades your tier and applies cosmetic effects
   - Reach "Chad" tier for maximum buffs

3. **Asymmetry**: 15% chance each use causes temporary weakness/mining fatigue (asymmetry penalty)

## Future Expansion Ideas

- Custom player model overlays for each tier
- NPC cosmetic surgeons for removing asymmetry
- Custom skins/cosmetics per tier
- Multiplayer leaderboards
- More detailed tier progression and requirements
- Cosmetic surgery mechanics with cost system

## Building

```bash
./gradlew build
```

The compiled jar will be in `build/libs/`

## Notes

- Currently uses Creative Mode for tier progression
- Framework ready for Survival mode grinding mechanic
- Item NBT data tracks tier progression on the hammer itself
- Player persistent data tracks overall tier status

Enjoy the grindset! 💪
