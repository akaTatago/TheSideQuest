# LDTS_T13_G02 - The Side Quest

## Game Description

The Side Quest is a top-down view 2D RPG game where the player has to complete a certain number of objectives (called side quests), in a world full of enemies in order to get to the final objective. These objectives are given by different NPCs (not playable characters) and can vary between eliminating a certain number of enemies, getting a certain item, transporting an item to a defined place or rescuing another NPC. Besides being closer to the end of the game, by completing these side quests the main characters get certain power ups like more range of attack and new weapons.
The gameplay loop will be heavily inspired by the older games in The Legend of Zelda series.

This project is being developed by **Tiago Filipe** (up202406903@up.pt), **António Sousa** (up202407409@up.pt) and **Francisco Neto** (up202406841@up.pt) as part of the LDTS 2025-26 course.

## Implemented Features
* **4-Directional Movement** – Use the arrow keys or WASD to control the main character (represented by a black '#').
* **Main Menu** – Allows the player to view the game controls, load an existing save, start a new game, or exit.
* **World Loader** – A parser generates the world by reading data from text files, dynamically loading elements and assets.
* **Save System** – Player progress and state are saved to a text file via the pause menu or automatically upon closing the window.
* **Save Loading** – Resume game progress by loading existing save files.
* **Collectible Items** – Items are automatically collected when the player walks over them.
* **Inventory System** – Collected items are stored and displayed in a dedicated inventory menu.
* **Enemies** – Various enemy types with unique behaviors are scattered throughout the world and will attack the player.
* **Combat System** – The player can use a sword to attack nearby enemies, who have a chance to drop items upon defeat.
* **NPC Quests** – Completing objectives assigned by NPCs grants the player rewards.
* **Quest Log** – Tracks both currently active and previously completed quests in the quests menu.

## Planned Features
* All planned features were implemented.

## Design
### General Structure

<p align="center" justify="center">
  <img src="images/UML.png"/>
</p>
<p align="center">
  <b><i>Fig 1. General UML Diagram</i></b>
</p>


### Model-View-Controller (MVC) Architectural Pattern
#### Problem in Context
When developing a game with a graphical user interface and complex logic, mixing the code responsible for data management, user input processing, and screen rendering leads to unorganized code. This violation of the Single Responsibility Principle makes the application difficult to maintain, test, and expand.
#### The Pattern
We applied the MVC architectural pattern. This pattern separates the application into three interconnected parts:
- Model: Represents the data and the rules of the game (ex: PlayerCharacter, TitleMenu).
- View: Responsible for displaying the model data on the interface (ex: WorldViewer, NPCViewer).
- Controller: Handles user input and updates the model (ex: EnemyController, PlayerController).

This pattern fits perfectly as it allows us to swap the GUI without affecting the game logic and makes unit testing the logic much easier.

#### Implementation
The following diagram illustrates how the MVC pattern is structured in our game:

<p align="center" justify="center">
  <img src="images/MVC.png"/>
</p>
<p align="center">
  <b><i>Fig 2. MVC UML Diagram</i></b>
</p>

The classes can be found in the following files:
- [model](../src/main/java/model)
- [viewer](../src/main/java/viewer)
- [controller](../src/main/java/controller)

#### Consequences
- Testability: The game logic can be tested independently of the user interface.
- Modularity: Visuals can be changed easily without touching the logical structure of the game.
- Single Responsibility: Each element is clearly separated in 3 distinct classes with distinct responsibilities.

### Game States
#### Problem in Context
Since our game has different phases of gameplay like a title menu, the actual gameplay, multiple menus, and a game over screen, handling the flow between these screens would require modifying the main loop logic with complex conditional logic (like a lot of if and if-else statements), which violates the Open/Closed Principle.

#### The Pattern
To simplify this logic, we decided to implement the State Pattern. This pattern allows an object to alter its behavior when its internal state changes. We represented each state of the game object as a separate class implementing a common abstract class `State`. The Game class just calls the current state `update()` and `draw()` methods on loop.

#### Implementation
The following diagram illustrates how our implementation of the State pattern is structured:

<p align="center" justify="center">
  <img src="images/States.png"/>
</p>
<p align="center">
  <b><i>Fig 3. State UML Diagram</i></b>
</p>

The classes can be found in the following files:
- [Game](../src/main/java/game/Game.java)
- [State Abstract Class](../src/main/java/states/State.java)
- [State Classes Package](../src/main/java/states)

#### Consequences
- Organization: Logic specific to one state (like menu navigation) is contained within its own class.
- Extensibility: Adding a new state involves just creating a new class extending State without modifying the core Game loop.

### Game Loop
#### Problem in Context
To ensure the game runs at a consistent speed regardless of the computer specs, we needed a mechanism to decouple the game speed from the hardware capabilities, otherwise the execution speed would depend entirely on the computer's processor power.

#### The Pattern
We used the **Game Loop pattern**. This pattern is essentially an infinite loop that keeps the game running. In each iteration of the loop, the game performs the following tasks:
1. Process input.
2. Update game data based on user input.
3. Redraw all game data.
4. Wait for a few milliseconds.

#### Implementation
The loop is implemented in the `Game` class, inside the `run()` method. It uses `Thread.sleep()` to pause the execution at the end of every frame to maintain the target frame rate.
An explanation is also provided in the following diagram:

<p align="center" justify="center">
  <img src="images/GameLoop.png"/>
</p>
<p align="center">
  <b><i>Fig 4. Game Loop UML Diagram</i></b>
</p>

The classes can be found in the following files:
- [Game](../src/main/java/game/Game.java)

#### Consequences
- Consistency: The game now runs at the same speed on any computer.
- Autonomy: The game elements keep being updated even when there’s no user input.

### Strategy Pattern
#### Problem in Context
For the different enemies to have different behaviors based on their types, we needed to check the type of each enemy before changing its state. However, hardcoding these behaviors into the Enemy class using if-else blocks would make the class huge and rigid.
#### The Pattern
To avoid this problem, we used the Strategy pattern to define a family of distinct algorithms, independent of the enemy that uses them.

#### Implementation
Every Enemy object has a MoveStrategy field that independently calculates its next movement, as shown in the following diagram:

<p align="center" justify="center">
  <img src="images/Strategy.png"/>
</p>
<p align="center">
  <b><i>Fig 5. Enemy Strategy UML Diagram</i></b>
</p>

The classes can be found in the following files:
- [Enemy](../src/main/java/model/world/elements/enemy/Enemy.java)
- [MoveStrategy Interface](../src/main/java/model/world/elements/enemy/strategies/MoveStrategy.java)
- [Strategy Classes Package](../src/main/java/model/world/elements/enemy/strategies)

#### Consequences
- Reusability: Different enemy types can share a movement algorithm without code duplication.
- Interchangeability: Each enemy can change its movement logic at runtime.

### Factory Method
#### Problem in Context
Since creating NPCs, enemies, and items requires complex initializations, doing that directly in the parser using `new Enemy(...)` would lead to duplicated code and high coupling to concrete classes.
#### The Pattern
To simplify this process, we used the Factory Method pattern as a way to encapsulate item, enemy, and NPC instantiation logic.

#### Implementation
NPC, Item, and Enemy object creation is made by a separate factory class that has a method that receives the object specifications as parameters and returns the desired object. An explanation is also provided in the following diagram:

<p align="center" justify="center">
  <img src="images/Factory.png"/>
</p>
<p align="center">
  <b><i>Fig 6. Factory Method UML DIAGRAM</i></b>
</p>

The classes can be found in the following files:
- [NPC Factory](../src/main/java/model/world/elements/npc/NPCFactory.java)
- [Enemy Factory](../src/main/java/model/world/elements/enemy/EnemyFactory.java)
- [Item Factory](../src/main/java/model/world/elements/item/ItemFactory.java)

#### Consequences
- Decoupling: The RoomParser code does not need to interact with object construction details.
- Readability: Creating an object becomes easier to understand with a specific method call.
- Centralization: If a change on how the enemies are created is needed, only the EnemyFactory class has to be changed.

### Template Method
#### Problem in Context
Every viewer needs access to the screen to prepare the graphic objects and then draw their specific elements. Duplicating this setup logic in every viewer class would lead to code redundancy.
#### The Pattern
The Template Method pattern defines a blueprint on what steps the subclasses should take to draw the specific elements.
#### Implementation
The Viewer abstract class has a template method called draw(Gui gui) that acts as an entry point for rendering logic and calls the drawElements(GUI gui) method, defined by its subclasses.

The classes can be found in the following files:
- [Viewer Abstract Class](../src/main/java/viewer/Viewer.java)
- [Viewer Classes Package](../src/main/java/viewer)

#### Consequences
- Decoupling: The RoomParser code does not need to interact with object construction details.
- Readability: Creating an object becomes easier to understand with a specific method call.
- Centralization: If a change on how the enemies are created is needed, only the EnemyFactory class has to be changed.

### Facade Pattern
#### Problem in Context
Exposing all the complex setup of the Lanterna library to every part of the game that uses it would make the code messy and highly couples, so it's better to hidde it from the rest of the classes.
#### The Pattern
The **Facade Patterns** pattern allow us to define a simplified interface of a complex system (Lanterna) for the rest of the game to use.
#### Implementation
In our code the GUI class initializes the screen, font and terminal used by the Lanterna so the rest of the game doesn't need to deal with it.

The class can be found in the following files:
- [GUI Class](../src/main/java/game/GUI.java)

#### Consequences
- Simplicity: Provides a clen and simple interface to interact with the screen.
- Modularity: This way the game relies on the GUI class, not directly on Lanterna.
- Maintainability: To change the rendering library used, only the GUI class need to be updated.


## CODE SMELLS
### Long RoomParser
The RoomParser class implements a state machine via a series of if-else statements combined with a nested chain of conditionals to identify each character (#, Z, K, L...) and create the corresponding element. While refactoring this class to use a different element factory for each character was an option, we decided against it. Even though this approach violates the Single Responsibility Principle, implementing a factory pattern here would significantly increase the complexity of a parser that reads a relatively small set of characters, making the code harder to read linearly.

### Instance Checks
In WorldController and PlayerCharacterController, object types are often inspected using instanceof to determine behavior. By doing this, our code does not fully apply polymorphism and violates the Open/Closed Principle. However, since the majority of the interactions in which these checks are used involve multiple systems (e.g., Inventory, Save), we decided to keep this logic in the controllers. This allows us to keep the model classes simpler and strictly focused on data.

### Menu Viewers Code Duplication
Although multiple menu viewers in the game display different content, the code used to iterate through the options and draw them is very similar in each one. We decided to keep this duplication because every menu renders information slightly differently. Creating a single generic renderer would likely remove this flexibility, resulting in a highly rigid class that is harder to maintain.

### TESTING

- Test coverage report.
<p align="center" justify="center">
  <img src="images/TestCoverage.png"/>
</p>
<p align="center">
  <b><i>Fig 7. Test Coverage</i></b>
</p>

- Mutation testing report.
<p align="center" justify="center">
  <img src="images/MutationTests.png"/>
</p>
<p align="center">
  <b><i>Fig 8. Mutation Testing</i></b>
</p>

### SELF-EVALUATION

- António Sousa: 33%
- Francisco Neto: 33%
- Tiago Filipe: 33%