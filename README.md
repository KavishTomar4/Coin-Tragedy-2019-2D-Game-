# Coin Tragedy

A 2D stealth game built from scratch in **core Java** (AWT/Swing, no game engine), originally written in 2018–19.

You play as **Zuth**, a thief breaking into a three-floor house. Steal **12 coins** without getting caught by the house owner, **Zakiti**. You can't fight, so your only defence is to hide.

## Gameplay

- Sneak through the rooms of the house (entry area, kitchen, bedroom and the rooms on the upper floors) and use the staircases to move between floors.
- Collect all 12 coins hidden around the house.
- If Zakiti spots you, he grabs you and you lose. Duck into a **cupboard, under a bed or behind a sofa** to stay out of sight.
- Reach the end with all the coins to win.

## Controls

| Key | Action |
|---|---|
| `A` / `D` | Walk left / right |
| `Shift` | Run |
| `O` / `L` (with `A` / `D`) | Go up / down a staircase |
| `F` | Hide (near a cupboard, bed or sofa) |
| `R` | Collect |
| `Esc` | Pause |

The same instructions are available in-game from the main menu.

## Running the game

**Requirements:** JDK 8 or newer.

1. Clone the repo:
   ```bash
   git clone https://github.com/KavishTomar4/Coin-Tragedy-2D-Game-made-in-Java.git
   cd Coin-Tragedy-2D-Game-made-in-Java
   ```
2. Open the folder in IntelliJ IDEA, Eclipse or VS Code, and mark `src` as the source folder.
3. Run `src/MainGame/launcher.java`.

Or from the command line:

```bash
mkdir bin
javac -d bin -sourcepath src src/MainGame/launcher.java
cp -r src/Models src/Audio src/worldFile bin/     # copy the game's assets next to the classes
java -cp bin MainGame.launcher
```

On Windows PowerShell, use `xcopy src\Models bin\Models /E /I` (and the same for `Audio` and `worldFile`) instead of `cp -r`.

## Project structure

The code is organised into one package per concern:

| Package | What it does |
|---|---|
| `MainGame` | Entry point (`launcher`), game loop (`Game`), window (`display`), resource loading |
| `States` | Menu, instructions, gameplay, pause, win and lose states |
| `Entity` | The player (`Zuth`) and base entity classes |
| `EnemyZakiti` | The house owner: patrol, chase and grab behaviour |
| `Rooms`, `RoomsManager`, `World` | The house layout and each room |
| `HideableEntity` | Cupboards, bed and sofa you can hide in |
| `CollectableEntity` | The 12 coins and other collectable items |
| `Stairs`, `Tiles`, `StaticEntity` | Staircases, tiles and static scenery |
| `Animations`, `LoadImage`, `Assets` | Sprite sheets, animation and image loading |
| `UIManager`, `KeyManager`, `Handler` | Buttons, keyboard input and shared game state |
| `Models`, `Audio`, `worldFile` | Images, sound effects and the world data file |

## About this repo

The original source was lost, so this code was **recovered by decompiling the compiled game** (`.exe` → `.jar` → `.class` → `.java`). Package structure, class names and assets are intact. Original comments and some local variable names were lost in compilation, so the code reads a bit rough in places and could use a cleanup.

## Ideas for the future

- Replace the long collision chains with a cleaner movement and collision system
- Add more levels and more than one enemy
- Add a high-score or best-time screen
- Package it as a runnable `.jar` release

## Credits

Game design, code and art: **Kavish Tomar**.
Some sound effects appear to come from [Freesound](https://freesound.org); check the filenames in `src/Audio` for the original authors and licences.
