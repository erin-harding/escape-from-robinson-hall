# escape-from-robinson-hall
Text-based Java OOP escape room set in Robinson Hall
# Escape from Robinson Hall

A text-based Java escape room built as a final project for CS 04113 (Introduction to Object-Oriented Programming). Players have a simulated 10-minute countdown timer to explore three rooms inside Robinson Hall, collect clues and key items, clear a hallway challenge, and answer Java trivia questions to escape before time runs out.

## Features
* **Simulated Countdown Timer:** Starts at `10:00` (`600` seconds) and deducts time for inspecting areas, picking up items, requesting hints, moving between rooms, and incorrect answers.
* **Three Explorable Rooms:** Lobby (`Room1`), Lab Room 325 (`Room2`), and Classroom 323 (`Room3`), each with a unique instructor, scenery clue, decoy items, and required key item.
* **Hallway Transition Puzzle:** An interactive elevator math challenge (or slower stairs option) between Room 1 and Room 2.
* **Inventory & Input Validation:** Dynamic `ArrayList` backpack tracking, case-insensitive item and answer matching, and loop-based validation to prevent crashes on invalid inputs.
* **Console Visuals:** Custom ASCII art and console screen clearing using BlueJ's `\u000C` form-feed character.

## Project Structure
* **`GameDriver.java`** — Driver class containing `main()`, the game loop, menus, input validation, and end-game screens.
* **`Player.java`** — Tracks player state, backpack `ArrayList`, countdown math, and `MM:SS` timer formatting.
* **`RoomDesign.java`** — Reusable room blueprint using object composition to bundle a room's instructor and items.
* **`Instructor.java`** — Blueprint for room gatekeepers with hidden (`private`) trivia answers and case-insensitive checking.
* **`Item.java`** — Blueprint for clues, decoys, and key items, including ASCII art and collectibility flags.
* **`Room1.java`, `Room2.java`, `Room3.java`** — Supporting builder classes using `static create()` methods to populate each room.

## How to Run (BlueJ Recommended)
1. Download the repository folder (**Code → Download ZIP**, then extract the files).
2. Double-click **`package.bluej`** to open the project directly in **BlueJ**, then click **Compile**.
3. Right-click **`GameDriver`** and select `void main(String[] args)` to launch the game in the terminal window.

*(Note: The `\u000C` screen-clear character is designed specifically for BlueJ's terminal window; the game runs in standard command lines too, though screens will scroll instead of clearing.)*
