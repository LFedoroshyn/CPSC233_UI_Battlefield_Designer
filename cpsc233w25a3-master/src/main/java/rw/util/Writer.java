package rw.util;

import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.enums.WeaponType;

import java.io.File;
import java.io.FileWriter;

/**
 * Writer class for the PredaCon VS Maximal battle editor gui
 * Saves files to later be loaded
 * @Author Logan Fedoroshyn
 * @Email logan.fedoroshyn@ucalgary.ca
 * @Tutorial T4
 * @Date 2025-04-07
 */
public class Writer {

    /**
     * Saves the battle data to the given comma separated values text file
     * @param file the given txt file
     * @param battle the current battle being saved
     * @return true iff the file saves successfully, false if it encounters any errors
     */
    public static boolean Save(File file,Battle battle) {
        try {
            //set up file and add rows and column count
            FileWriter writer = new FileWriter(file);
            int rows = battle.getRows();
            int columns = battle.getColumns();
            writer.write(rows+"\n");
            writer.write(columns+"\n");

            //loops through the battle index's and saves any important entity data to the line representing its position
            for (int i = 0; i < rows;i++){
                for (int j = 0; j < columns;j++){

                    if (!(battle.getEntity(i,j)==null)){
                        if(battle.isMaximal(i,j)) { //saves maximal data
                            Maximal maximal = (Maximal)battle.getEntity(i,j);
                            writer.write(i + "," + j + "," + "MAXIMAL," + maximal.getSymbol()+","+ maximal.getName()+","+maximal.getHealth()+","+maximal.weaponStrength()+","+maximal.armorStrength()+"\n");
                        } else if (battle.isPredaCon(i,j)) {//saves predacon data
                            PredaCon predaCon = (PredaCon)battle.getEntity(i,j);
                            char weaponSymbol;
                            if (predaCon.getWeaponType().equals(WeaponType.LASER)){
                                weaponSymbol = 'L';
                            } else if (predaCon.getWeaponType().equals(WeaponType.TEETH)){
                                weaponSymbol = 'T';
                            } else {
                                weaponSymbol = 'C';
                            }
                            writer.write(i + "," + j + "," + "PREDACON," + predaCon.getSymbol()+","+ predaCon.getName()+","+predaCon.getHealth()+","+weaponSymbol+"\n");
                        } else { //entity is a wall
                            writer.write(i+","+j+",WALL"+"\n");
                        }
                    } else { //regular floor
                        writer.write(i+","+j+"\n");
                    }
                }
            }

            writer.close();
            return true;
        } catch (Exception e){
            return false;
        }
    }
}
