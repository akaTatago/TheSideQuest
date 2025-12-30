# LDTS_T13_G02 - The Sidequest

<p align="center" justify="center">
  <img src="docs/images/Title.png"/>
</p>

The Side Quest is a top-down view 2D RPG game where the player has to complete a certain number of objectives (called side quests), in a world full of enemies in order to get to the final objective. These objectives are given by different NPCs (not playable characters) and can vary between eliminating a certain number of enemies, getting a certain item, transporting an item to a defined place or rescuing another NPC. Besides being closer to the end of the game, by completing these side quests the main characters get certain power ups like more range of attack and new weapons.
The gameplay loop will be heavily inspired by the older games in The Legend of Zelda series.

This project is being developed by **Tiago Filipe** (up202406903@up.pt), **António Sousa** (up202407409@up.pt) and **Francisco Neto** (up202406841@up.pt) as part of the LDTS 2025-26 course.

More details about the features, design patterns and UMLs can be found in th [docs](./docs) folder.

## Features
* **4-Directional Movement** – Use the arrow keys or WASD to control the main character (represented by a black '#').
* **Main Menu** – Allows the player to view controls, load an existing save, start a new game, or exit.
* **World Loader** – A parser generates the world by reading data from text files, dynamically loading elements and assets.
* **Save System** – Player progress and state are saved to a text file via the pause menu or automatically upon closing the window.
* **Save Loading** – Resume game progress by loading existing save files.
* **Collectible Items** – Items are automatically collected when the player walks over them.
* **Inventory System** – Collected items are stored and displayed in a dedicated inventory menu.
* **Enemies** – Various enemy types with unique behaviors are scattered throughout the world and will attack the player.
* **Combat System** – The player can use a sword to attack nearby enemies, who have a chance to drop items upon defeat.
* **NPC Quests** – Completing objectives assigned by NPCs grants the player rewards.
* **Quest Log** – Tracks both currently active and previously completed quests in the quests menu.

## Screenshots
<p justify="center">
  <img src="docs/images/TitleMenu.png"/>
</p>
<p align="center">
  <b><i>Fig 1. Title Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/TutorialMenu.png"/>
</p>
<p align="center">
  <b><i>Fig 2. Tutorial Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/SaveSelectingMenu.png"/>
</p>
<p align="center">
  <b><i>Fig 3. Save Selecting Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/NewSaveMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 4. Save Creation Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/SaveLoadingMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 5. Save Loading Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/Gameplay.png"/>
</p>
<p align="center">
      <b><i>Fig 6. Gameplay Showcase</i></b>
</p>

<p justify="center">
  <img src="docs/images/Inventory.png"/>
</p>
<p align="center">
      <b><i>Fig 7. Inventory Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/QuestLog.png"/>
</p>
<p align="center">
      <b><i>Fig 8. Quests Log Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/PauseMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 9. Pause Menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/ExitMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 10. Leaving to Title Menu screen</i></b>
</p>

<p justify="center">
  <img src="docs/images/ConfrimQuitMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 11. Confirm exit menu</i></b>
</p>

<p justify="center">
  <img src="docs/images/GameOverMenu.png"/>
</p>
<p align="center">
      <b><i>Fig 12. Game Over screen</i></b>
</p>
