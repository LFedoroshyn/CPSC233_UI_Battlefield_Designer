# Information
This program is a battle editor for the Maximal vs PredaCon simulation program.

Written by Logan Fedoroshyn (logan.fedoroshyn@ucalgary.ca) and Jonathon Hudson (jwhudson@ucalgary.ca)

# What is does
This program creates a graphical interface for users to build and edit battles that can later be run in the simulation. 

It gives users the ability to make any size battle, and add or remove PredaCons, Maximals, and walls. 

# How to run it
java --module-path "C:\Program Files\Java\javafx-sdk-23.0.2\lib" --add-modules
javafx.controls,javafx.fxml rw.app.Main

where --module-path "C:\Program Files\Java\javafx-sdk-23.0.2\lib is the location of installation of JavaFX23

To run .jar;

java --module-path "C:\Program Files\Java\javafx-sdk-23.0.2\lib" --add-modules
javafx.controls,javafx.fxml -jar CPSC233W25A3.jar

# How to interact with it

To create a new map; add the number of rows and columns in the Battle Size boxes, and select create new battle

To Load a map, under file, select load, and choose the battle.txt file or another txt file to load. 

To Save a map, under file, select saveAs, and choose a txt file to override, or select save, and battle.txt will be used to save. 

For information, under help, select About

To add entities, ensure a map is created or loaded, then under the dropbox next to map display, select an entity type to add.
When adding Maximals or PredaCons, ensure the data under edit map is filled in

For PredaCons, they need a one character symbol, a name that has a minimum length of 1, a positive integer health value, and a weapon from the dropdown

For Maximals, they need a one character symbol, a name that has a minimum length of 1, a positive integer health, attack and armour value,

Walls do not need any extra values

To Remove Entities ensure a map is created or loaded, then under the dropbox next to map display, select the remove entity from the entity to add dropdown menu. 
Then, click on any entity that is not one of the outside walls and they will be removed

When hovering over any entity on the battle, their information will be displayed in the details text area

Any errors will be displayed in the lower bar on the left and right side

HAPPY BATTLE BUILDING