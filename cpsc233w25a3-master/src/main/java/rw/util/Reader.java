package rw.util;

import rw.app.MainController;
import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.battle.Wall;
import rw.enums.WeaponType;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Class to assist reading in battle file
 *
 * @author Jonathan Hudson & Logan Fedoroshyn
 * @version 2.0
 */
public final class Reader {
    /**
     * Reads the CSV txt file and attempts to translate it into a new world object
     *
     * @param file the txt file being read
     * @return the new battle object
     * @author Logan Fedoroshyn  ADAPTED FROM CPSC233A2LF Monsters Vs Heroes
     * @tutorial T04
     * @date 03/31/25
     */
    public static Battle loadBattle(File file) {

        //THE FOLLOWING CODE IS ADAPTED FROM THE READER FUNCTION FROM CPSC233A2LF MONSTERS VS HEROES WRITTEN BY ME (LOGAN FEDOROSHYN)
        //git link; https://csgit.ucalgary.ca/logan.fedoroshyn/CPSC233A2LF

        final int ROW = 0;
        final int COLUMN = 1;
        final int TYPE = 2;
        final int SYMBOL = 3;
        final int NAME = 4;
        final int HEALTH = 5;
        final int WEAPONCHAR = 6;
        final int ATTACK = 6;
        final int ARMOUR = 7;
        try {
            Scanner scanner = new Scanner(file);
            //gets the top 2 lines of the file and sets rows and columns equal to those numbers
            int rows = scanner.nextInt();
            int columns = scanner.nextInt();
            //creates a new world of size row*columns
            Battle battle = new Battle(rows,columns);

            while (scanner.hasNextLine()) { //while there are unread lines in the file

                String line = scanner.nextLine();
                String[] lineArray = line.split(","); //splits the line into an array divided by the commas

                if (lineArray.length > 2) { //indicates an entity, rather than floor
                    //declaring variables from split line array
                    int row = Integer.parseInt(lineArray[ROW]);
                    int column = Integer.parseInt(lineArray[COLUMN]);
                    String type = lineArray[TYPE];

                    if (type.equals("PREDACON")){ //gets predacon exclusive data
                        char symbol = lineArray[SYMBOL].charAt(0);
                        String name = lineArray[NAME];
                        int health = Integer.parseInt(lineArray[HEALTH]);
                        char weaponChar = lineArray[WEAPONCHAR].charAt(0);

                        WeaponType weaponType = WeaponType.getWeaponType(weaponChar);
                        PredaCon predaCon = new PredaCon(symbol,name,health,weaponType);
                        battle.addEntity(row,column,predaCon);
                    } else if (type.equals("MAXIMAL")){ //gets maximal exclusive data
                        char symbol = lineArray[SYMBOL].charAt(0);
                        String name = lineArray[NAME];
                        int health = Integer.parseInt(lineArray[HEALTH]);
                        int attack = Integer.parseInt(lineArray[ATTACK]);
                        int armour = Integer.parseInt(lineArray[ARMOUR]);
                        Maximal maximal = new Maximal(symbol,name,health,attack,armour);
                        battle.addEntity(row,column,maximal);
                    } else if (type.equals("WALL")) { //adds the one wall that will ever exist
                        battle.addEntity(row,column, Wall.getWall());
                    }

                }
            }
            return battle;

        } catch (Exception e) {
            return null;
        }

    }
}
