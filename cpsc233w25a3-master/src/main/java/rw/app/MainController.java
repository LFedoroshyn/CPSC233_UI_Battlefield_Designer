package rw.app;
//IMPORTS
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import rw.battle.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import rw.enums.Symbol;
import rw.enums.WeaponType;
import rw.util.Reader;
import rw.util.Writer;
import java.io.File;
import java.io.IOException;

/**
 * Controller functions for the PredaCon VS Maximal battle editor gui
 * @Author Logan Fedoroshyn
 * @Email logan.fedoroshyn@ucalgary.ca
 * @Tutorial T4
 * @Date 2025-04-07
 */
public class MainController {

    @FXML
    private Font x3;
    @FXML
    private Color x4;

    //JAVAFX ID's
    public TextField rows;
    public TextField columns;
    public AnchorPane mapPane;
    public Label leftBox;
    public Label rightBox;
    public ChoiceBox addingEntity;
    public TextArea details;
    public TextField pSymbol;
    public TextField pName;
    public TextField mSymbol;
    public TextField mName;
    public TextField pHealth;
    public TextField mHealth;
    public ChoiceBox pWeapon;
    public TextField mAttack;
    public TextField mArmour;

    //Variables
    private int intRows;
    private int intColumns;
    private Battle battle;




    /**
     * Set up the window state
     */
    @FXML
    public void initialize() {
        //initialize the choiceboxes
        addingEntity.getItems().addAll("PredaCon","Maximal","Wall","Remove Entities");
        pWeapon.getItems().addAll("Teeth (4)","Claws (3)","Laser (2)");
    }

    /**
     * quit the program
     * runs after clicking quit in the upper menu
     */
    @FXML
    public void quit() {
        System.exit(0);
    }

    /**
     * causes an alert giving information about the program
     * runs after clicking about in the upper menu
     */
    @FXML
    public void aboutMe() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "This is a battle map editor and creator for PredaCons VS Maximals simulation\nAuthors: Logan Fedoroshyn & Jonathon Hudson\nEmail: logan.fedoroshyn@ucalgary.ca\nVersion: v2.0\nExtra Instruction in README");
        alert.show();
    }

    /**
     * saves the current battle to the default csv txt file; battle.txt
     */
    @FXML
    public void saveFile() {
        try{ //opening or creating battle.txt
            File fileSave = new File("battle.txt");
            fileSave.createNewFile();
            boolean saved = Writer.Save(fileSave,battle); //runs the writer.save function which will update the save file
            //updates status messages;
            if (saved){
                addLeftMessage("Saved to " + fileSave.getName(),false);
                addRightMessage("File saved successfully", false);
            } else {
                addLeftMessage("Failed to save "+fileSave.getName(),true);
                addRightMessage("File failed to save",true);
            }

        } catch (IOException e) {
            addLeftMessage("An Error Occurred", true);
            addRightMessage("File failed to save",true);
        }
    }

    /**
     * saves the current battle to a txt file of the users choice
     */
    @FXML
    public void saveAsFile(){
        //allows user to choose a txt file to save to
        final FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File("."));
        fileChooser.setInitialFileName("battle.txt");
        File fileSave = fileChooser.showOpenDialog(new Stage());
        boolean saved = Writer.Save(fileSave,battle); //saves to the selected file
        //Status messages updated;
        if (saved){
            addLeftMessage("Saved to " + fileSave.getName(),false);
            addRightMessage("File saved successfully", false);
        } else {
            addLeftMessage("Failed to save "+fileSave.getName(),true);
            addRightMessage("File failed to save",true);
        }

    }

    /**
     * loads a txt file chosen by the user and attempts to convert it to a battle
     */
    @FXML
    public void loadFile(){
        final FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialDirectory(new File("."));
        File fileLoad = fileChooser.showOpenDialog(new Stage());
        //allows user to choose a file

        if (!(Reader.loadBattle(fileLoad) == null)) { //updates the battle based on the file
            battle = Reader.loadBattle(fileLoad);
            updateMap();
            addRightMessage("Battle loaded successfully", false);
            addLeftMessage("Loaded " + fileLoad.getName(), false);
        } else {
            addLeftMessage("Ensure a valid battle txt file is loaded", true);
            addRightMessage("Battle failed to load", true);
        }
    }

    /**
     * takes the row and column in the text fields and creates a new battle of that size
     */
    @FXML
    public void buildNewMap() {
        if (isInt(rows) && isInt(columns)) {
            if (makeInt(rows) > 0 && makeInt(columns) > 0) {
                setIntRows();
                setIntColumns();
                battle = new Battle(intRows, intColumns);
                updateMap();
                addRightMessage("Battle made successfully",false);
            } else {
                addLeftMessage("ERROR; Rows and Columns must be positive integer values",true);
                addRightMessage("Battle creation failed",true);
            }
        } else {
            addLeftMessage("ERROR; Rows and Columns must be positive integer values",true);
            addRightMessage("Battle creation failed",true);
        }
    }

    /**
     * updates the visual grid pane to reflect the current battle. This can be called anytime the grid pane needs updated
     */
    @FXML
    public void updateMap() {

        //creates the boundary walls that aren't actually part of the battle but just for visual aid
        GridPane map = new GridPane();
        for (int i=0; i< battle.getRows()+2;i++) {
            for (int j = 0; j<battle.getColumns()+2;j++) {
                if(i==0||j==0||i==battle.getRows()+1||j==battle.getColumns()+1) {
                    //iff one of the i or j indexes are on the edge of the grid, will a wall be added
                    Button button = new Button(String.valueOf(Symbol.WALL.getSymbol()));
                    //updates status messages when interacting with these buttons
                    button.setOnMouseClicked(mouseEvent -> addLeftMessage("Cannot replace or remove outer walls",true));
                    button.setOnMouseEntered(mouseEvent -> {details.setText("Outer Wall");addRightMessage("Displaying wall data ",false);});
                    button.setMinSize(30,30);
                    map.add(button, j, i); //adds the button to the grid pane
                }
            }
        }


        for (int i=0; i < battle.getRows(); i++) {
            for (int j=0; j < battle.getColumns(); j++) {
                String symbolStr;
                if (!(battle.getEntity(i, j) == null)) { //checks if an entity exists at that i,j index on battle

                    char symbol = battle.getEntity(i, j).getSymbol(); //adding a button with the symbol of the entity that is present in battle
                    symbolStr = String.valueOf(symbol);
                } else {
                    symbolStr = String.valueOf(Symbol.FLOOR.getSymbol());
                }

                //adds a button with the correct symbol to the grid pane
                Button button = new Button(symbolStr);
                int finalI = i;
                int finalJ = j;
                button.setOnMouseClicked(mouseEvent -> {addEntity(finalI, finalJ);}); //allows the user to update the entity with a button click
                button.setOnMouseEntered(mouseEvent -> showData(finalI,finalJ)); //allows data to be shown by hovering over the button
                button.setMinSize(30,30);

                map.add(button,j+1,i+1); //+1 accounts for outer wall padding

            }
        }

        //removes previous grid pane, then adds the new one
        if (!mapPane.getChildren().isEmpty()) {
            mapPane.getChildren().removeFirst();
        }
        mapPane.getChildren().add(map);
        addRightMessage("Battle Updated",false);

    }


    /**
     * Shows the data of the entity at the row and column of the grid pane as it relates to the battle positioning
     * displays the data in the details text area
     * @param row the row index value
     * @param column the column index value
     */
    @FXML
    public void showData(int row, int column) {
        if (!(battle.getEntity(row, column) == null)) { //checks if an entity exists
            if (battle.isPredaCon(row,column)) { //the entity is a predacon
                PredaCon predaCon = (PredaCon)battle.getEntity(row,column);
                //formats the Predacon data to a string
                String string = "Type: PredaCon\nName: " + predaCon.getName() + "\nSymbol: " + predaCon.getSymbol() +"\nHealth: " + predaCon.getHealth() + "\nWeapon type: " +predaCon.getWeaponType();
                details.setText(string);
                addRightMessage("Displaying PredaCon data",false);

            } else if (battle.isMaximal(row,column)) { //the entity is a maximal
                Maximal maximal = (Maximal)battle.getEntity(row,column);
                //formats the maximal data to a string
                String string = "Type: Maximal\nName: " + maximal.getName() + "\nSymbol: " + maximal.getSymbol() +"\nHealth: " + maximal.getHealth() + "\nAttack Strength: " +maximal.weaponStrength() + "\nDefense Strength: "+maximal.armorStrength();
                details.setText(string);
                addRightMessage("Displaying maximal data",false);

            } else { //Wall data is displayed
                details.setText("Wall");
                addRightMessage("Displaying wall data ",false);
            }

        } else { //with no entity, floor data is displayed
            details.setText("Floor");
            addRightMessage("Displaying floor data",false);
        }

    }

    /**
     * adds an entity from the gui to battle
     * @param row row index the entity will be added to
     * @param column column index the entity will be added to
     */
    @FXML
    public void addEntity(int row,int column) {
        if (!(addingEntity.getValue() == null)) {
            if (addingEntity.getValue().equals("PredaCon")) {
                addPredaCon(row, column);
            } else if (addingEntity.getValue().equals("Maximal")) {
                addMaximal(row, column);
            } else if (addingEntity.getValue().equals("Wall")) {
                addWall(row, column);
            } else if (addingEntity.getValue().equals("Remove Entities")) { //also for removing an entity
                removeEntity(row, column);
            }
        } else { //if dropdown is on null selection
            addLeftMessage("Please select an entity to add from the dropdown",true);
            addRightMessage("Failed to add entity",true);

        }
    }

    //HELPER FUNCTIONS;

    /**
     * creates predacon with the entered values and adds it to the battle
     * @param row row index the entity will be added to
     * @param column row index the entity will be added to
     */
    private void addPredaCon(int row, int column){
        //gets the many values from the text fields or dropdowns. If a value is null, it means it was an invalid input and the entity is not added
        Character symbol = getSymbol(pSymbol);
        if (symbol == null){
            return;
        }
        String name = getName(pName);
        if (name == null){
            return;
        }
        Integer health = getPositiveInt(pHealth,"Health");
        if (health == null){
            return;
        }
        WeaponType weaponType = getWeapon();
        if (weaponType == null){
            return;
        }
        PredaCon predaCon = new PredaCon(symbol,name,health,weaponType);
        battle.addEntity(row,column,predaCon);
        updateMap();
        addLeftMessage("PredaCon "+name+" added successfully",false);
    }


    /**
     * creates maximal with the entered values and adds it to the battle
     * @param row row index the entity will be added to
     * @param column row index the entity will be added to
     */
    private void addMaximal(int row, int column){
        //gets the many values from the text fields or dropdowns. If a value is null, it means it was an invalid input and the entity is not added
        Character symbol = getSymbol(mSymbol);
        if (symbol == null){
            return;
        }
        String name = getName(mName);
        if (name == null){
            return;
        }
        Integer health = getPositiveInt(mHealth,"Health");
        if (health == null){
            return;
        }
        Integer attack = getPositiveInt(mAttack,"Attack");
        if (attack == null){
            return;
        }
        Integer armour = getPositiveInt(mArmour,"Armour");
        if (armour == null){
            return;
        }

        Maximal maximal = new Maximal(symbol,name,health,attack,armour);
        battle.addEntity(row,column,maximal);
        updateMap();
        addLeftMessage("Maximal "+name+" added successfully",false);
    }


    /**
     * adds a wall to the battle at the position of the indexes
     * @param row row index
     * @param column column index
     */
    private void addWall(int row, int column){
        battle.addEntity(row,column, Wall.getWall());
        updateMap();
        addLeftMessage("Wall was added successfully",false);
    }

    /**
     * attempts to remove an entity from the position of the indexes
     * if the position is empty, nothing can be removed
     * @param row row index
     * @param column column index
     */
    public void removeEntity(int row, int column) {

        if (battle.getEntity(row,column) == null){
            addLeftMessage("Nothing to delete", true);
            return;
        } else if (battle.isMaximal(row,column)) {
            battle.removeRobot(row, column);
            addLeftMessage("Maximal was removed successfully", false);
        } else if (battle.isPredaCon(row,column)) {
            battle.removeRobot(row, column);
            addLeftMessage("PredaCon was removed successfully", false);
        } else if (battle.getEntity(row,column).equals(Wall.getWall())){
            battle.removeNonRobot(row,column);
            addLeftMessage("Wall was removed successfully",false);
        }

        updateMap();
    }

    /**
     * Updates the right status message
     * @param message the string message
     * @param isError changes the font colour based on bool value
     */
    private void addRightMessage(String message, boolean isError){
        rightBox.setText(message);
        if (isError){
            rightBox.setTextFill(Color.RED);
        } else {
            rightBox.setTextFill(Color.GREEN);
        }
    }
    /**
     * Updates the left status message
     * @param message the string message
     * @param isError changes the font colour based on bool value
     */
    private void addLeftMessage(String message, boolean isError) {
        leftBox.setText(message);
        if (isError) {
            leftBox.setTextFill(Color.RED);
        } else {
            leftBox.setTextFill(Color.GREEN);
        }
    }

    //functions to verify and get user inputs from the text fields;


    /**
     * checks if the value in a textField is an integer
     * @param input content of a given textfield
     * @return true iff content was an int, false otherwise
     */
    private boolean isInt(TextField input) {
        int intInput;
        try {
            intInput = Integer.parseInt(input.getText()); //attempts to get int value of textfield

        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * converts the content of a textField to an integer, isInt should be run first to avoid errors
     * @param input the content of a given textfield
     * @return integer value of textfield
     */
    private Integer makeInt(TextField input) {
        return Integer.parseInt(input.getText());//gets int value of textfield
    }

    /**
     * gets the symbol from a given textfield
     * @param symbolText the content of the textField
     * @return the Character in the text field, or, null if the textField does not contain only a character
     */
    private Character getSymbol(TextField symbolText){
        String symbol = symbolText.getText();
        if (symbol.length() == 1){
            return symbol.charAt(0);
        } else {
            addLeftMessage("ERROR; Symbol must be one character",true);
            addRightMessage("Failed to add Entity",true);
            return null;
        }
    }

    /**
     * gets the positive int from a given textfield
     * @param intText the content of a text field
     * @param type what the int represents for error messaging
     * @return the int result, or null if the textField does not contain a positive integer
     */
    private Integer getPositiveInt(TextField intText, String type) {
        if (isInt(intText)){
            int num = makeInt(intText);
            if (num > 0){
                return num;
            } else{
                addLeftMessage("ERROR; " + type + " must be a positive integer",true);
                addRightMessage("Failed due to int error",true);
                return null;
            }
        } else {
            addLeftMessage("ERROR; " + type + " must be a positive integer",true);
            addRightMessage("Failed due to int error",true);
            return null;
        }
    }

    /**
     * gets the name from a given textfield
     * @param nameText the content of the textField
     * @return the String name in the text field, or, null if the textField is empty
     */
    private String getName(TextField nameText) {
        String name = nameText.getText();
        if (name.isEmpty()){
            addLeftMessage("ERROR; Name cannot be empty",true);
            addRightMessage("Failed to add Entity",true);
            return null;
        } else {
            return name;
        }
    }

    /**
     * gets the weapontype from the dropdown for adding PredaCons
     * @return the selected weapontype OR null if the dropdown was showing null
     */
    private WeaponType getWeapon() {
        if (pWeapon.getValue() == null){
            addLeftMessage("ERROR; Select a weapon-type from the dropdown menu",true);
            addRightMessage("Failed to add Entity",true);
            return null;
        } else{
            if (pWeapon.getValue().equals("Teeth (4)")) {
                return WeaponType.getWeaponType('T');
            } else if (pWeapon.getValue().equals("Claws (3)")) {
                return WeaponType.getWeaponType('C');
            } else if (pWeapon.getValue().equals("Laser (2)")) {
                return WeaponType.getWeaponType('L');
            } else{
                addLeftMessage("ERROR; Select a weapon-type from the dropdown menu",true);
                addRightMessage("Failed to add Entity",true);
                return null;
            }
        }
    }

    /**
     * sets the integer value rows from the textfield content
     */
    private void setIntRows(){
        intRows = makeInt(rows);
    }

    /**
     * sets the integer value columns from the textfield content
     */
    private void setIntColumns(){
        intColumns = makeInt(columns);
    }


}
