\# LDTS\_T13\_G02 \- The Side Quest

\#\# Game Description

The Side Quest is a top-down view 2D RPG game where the player has to complete a certain number of objectives (called side quests), in a world full of enemies  in order to get to the final objective. These objectives are given by different NPCs (not playable characters) and can vary between eliminating a certain number of enemies, getting a certain item, transporting an item to a defined place or rescuing another NPC. Besides being closer to the end of the game, by completing these side quests the main characters get certain power ups, like an additional health point, more range of attack and new weapons.

This project was developed by **\*\*Tiago Filipe\*\*** (up202406903@up.pt), **\*\*António Sousa\*\*** (up202407409@up.pt) and **\*\*Francisco Neto\*\*** (up202406841@up.pt) for LDTS 2025-26.

\#\# Implemented Features  
\- Start menu- in the start of the game there is a menu with the buttons **\*\*Start\*\*** and **\*\*Exit\*\***.

\#\# Planned Features  
\- 4 directional movement \- The main character can be moved by using the arrow keys or WASD.  
\- Multiple rooms \- By going out of the screen the main character is transported to a different room.  
\- Enemies \- Throughout the various rooms there will be groups of enemies trying to attack the main character.  
\- Attacking \- By pressing the “Z” key the main character swings his sword that can be used to eliminate enemies.  
\- NPC interactions \- The player will be able to interact with a variety of NPCs that will grant him quests that he must complete.  
\- Quests \- Objectives given by NPCs to the player that once completed  grant him a reward.

\#\# Design

\#\#\# Model-View-Controller (MVC) Architectural Pattern  
\#\#\#\# Problem in Context  
As the application grew, mixing the game logic with the rendering logic became problematic. This violation of the **\*\*Single Responsibility Principle\*\*** made the code hard to read, maintain, and test. For instance, changing the visual representation of a menu required modifying the class that held the menu data. We needed a way to separate the data and logic from the interface.

\#\#\#\# The Pattern  
We applied the **\*\*MVC architectural pattern\*\***. This pattern separates the application into three interconnected parts:  
\- Model: Represents the data and the rules of the game (ex: TitleMenu).  
\- View: Responsible for displaying the model data on the interface (ex: TitleMenuViewer).  
\- Controller: Handles user input and updates the model (currently integrated into the update() method of the models).

This pattern fits perfectly as it allows us to swap the GUI without affecting the game logic, and makes unit testing the logic much easier.

\#\#\#\# Implementation  
The following diagram illustrates how the MVC pattern is structured in our TitleMenu:

\<p align\="center" justify\="center"\>  
  \<img src\="images/MVC.png"/\>  
\</p\>  
\<p align\="center"\>  
  \<b\>\<i\>Fig 1\. MVC UML Diagram\</i\>\</b\>  
\</p\>

The classes can be found in the following files:  
\- \[Model Interface\](src/main/java/model/Model.java)  
\- \[Viewer Abstract Class\](src/main/java/viewer/Viewer.java)  
\- \[TitleMenu (Model \+ Controller)\](src/main/java/model/TitleMenu.java) \- Contains the data (buttons).  
\- \[TitleMenuViewer (View)\](src/main/java/viewer(TitleMenuViewer.java)) \- Knows how to draw the menu.

\#\#\#\# Consequences  
\- Testability: The game logic can be tested independently of the user interface.  
\- Modularity: Visuals can be changed easily without touching the logical structure of the menu.  
\- Complexity: It increases the number of classes, as we now need a viewer class for every model class.

\#\#\# Game States  
\#\#\#\# Problem in Context  
Since our game is planned to have different phases of gameplay like a title menu, the actual gameplay, a pause menu and a game over screen, handling the flow between these screens would require modifying the main loop logic with complex conditional logic, like a lot of if and if-else statements, which violates the Open/Closed.

\#\#\#\# The Pattern  
To simplify this logic we decided to implement the **\*\*State Pattern\*\***. This pattern allows an object to alter its behavior when its internal state changes. We represented each state of the game object as a separate class implementing a common abstract class State. The Game class just calls the current state update() and draw() methods on loop.  
\#\#\#\# Implementation  
The following diagram illustrates how our implementation of the State pattern is structured::

\<p align\="center" justify\="center"\>  
  \<img src\="images/State.png"/\>  
\</p\>  
\<p align\="center"\>  
  \<b\>\<i\>Fig 2\. State UML Diagram\</i\>\</b\>  
\</p\>

The classes can be found in the following files:  
\- \[Game\](src/main/java/model/Game.java)  
\- \[State Abstract Class\](src/main/java/states/State.java)  
\- \[TitleMenuState\](src/main/java/states/TitleMenuState.java)

\#\#\#\# Consequences  
\- Organization: Logic specific to one state (like menu navigation) is contained within its own class.  
\- Extensibility: Adding a new state involves just creating a new class extending State without modifying the core Game loop.

\#\#\# Game Loop  
\#\#\#\# Problem in Context  
To ensure the game runs at a consistent speed regardless of the computer specs, we needed a mechanism to decouple the game speed from the hardware capabilities, otherwise the execution speed would depend entirely on the computer's processor power.

\#\#\#\# The Pattern  
We used the **\*\*Game Loop pattern\*\***. This pattern is essentially an infinite loop that keeps the game running. In each iteration of the loop, the game performs the following tasks:  
1\. Process input.  
2\. Update game data based on user input.  
3\. Redraw all game data.  
4\. Wait for a few milliseconds.  
\#\#\#\# Implementation  
The loop is implemented in the Game class, inside the run() method. It uses Thread.sleep() to pause the execution at the end of every frame to maintain the target frame rate.  
\#\#\#\# Consequences  
\- Consistency: The game now runs at the same speed on any computer.  
\- Autonomy: The game elements keep being updated even when there’s no user input.

\#\#\# Future Design  
By the end of this project we expect to have a game structure similar to this:  
\<p align\="center" justify\="center"\>  
  \<img src\="images/Future.png"/\>  
\</p\>  
\<p align\="center"\>  
  \<b\>\<i\>Fig 3\. Future Structure UML Diagram\</i\>\</b\>  
\</p\>

\#\#\# TESTING

\- Test coverage report.  
\<p align\="center" justify\="center"\>  
  \<img src\="images/TestCoverage.png"/\>  
\</p\>  
\<p align\="center"\>  
  \<b\>\<i\>Fig 4\. Test Coverage\</i\>\</b\>  
\</p\>

\- Mutation testing report.  
\<p align\="center" justify\="center"\>  
  \<img src\="images/MutationTests.png"/\>  
\</p\>  
\<p align\="center"\>  
  \<b\>\<i\>Fig 5\. Mutation Testing\</i\>\</b\>  
\</p\>

\#\#\# SELF-EVALUATION

\- António Sousa: 33%              
\- Francisco Neto: 33%  
\- Tiago Filipe: 33%

