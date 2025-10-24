/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.presentation;

import java.util.*;
import RegisResQ.application.*;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Kyle Starr
 */
public class AnimalTableModel extends AbstractTableModel {
    String[] columnNames = new String[]{"Type", "Breed", "Name", "Sterilized", "Arrived"};
    List<Animal> animals;
    
    /**
     * Default constructor
     */
    public AnimalTableModel() {
        animals = null;
    }
    
    /**
     * Set method for the animals list
     * 
     * @param animals the list of animals 
     */
    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }
    
    /**
     * Gets the row count
     * 
     * @return the size of the animals ArrayList 
     */
    @Override
    public int getRowCount() {
        return animals.size();
    }
    
    /**
     * Gets the column count
     * 
     * @return the length of the column names list 
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }
    
    /**
     * Gets information on an animal dependent on where in the list they are
     * 
     * @param row the row value
     * @param column the column value
     * @return the animal column value
     */
    @Override
    public Object getValueAt(int row, int column) {
        Animal animal = animals.get(row);
        
        switch (column) {
            case 0:
                return animal.getSpecies();
            case 1:
                return animal.getBreed();
            case 2:
                return animal.getName();
            case 3:
                return animal.getSterilized();
            case 4:
                return animal.getDateArrived();
            default:
                throw new IllegalArgumentException("Invalid Column");
        }
    }
    
    /**
     * Gets the column name dependent on the value of the column
     * 
     * @param column the column value
     * @return a string value representing what the column value is
     */
    @Override
    public String getColumnName(int column) {
        String name = "";
        
        switch (column) {
            case 0:
                name = "Type";
                break;
            case 1:
                name = "Breed";
                break;
            case 2:
                name = "Name";
                break;
            case 3:
                name = "Sterilized";
                break;
            case 4:
                name = "Arrived";
                break;
            default:
                throw new IllegalArgumentException("Invalid Column");
        }
        
        return name;
    }
}
