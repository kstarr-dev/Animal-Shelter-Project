/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.presentation;

/**
 *
 * @author Kyle Starr
 */
public abstract class AbstractTableModel {
    /**
     * Gets the row count
     * 
     * @return the size of the animals ArrayList 
     */
    abstract int getRowCount();
    
    /**
     * Gets the column count
     * 
     * @return the length of the column names list 
     */
    abstract int getColumnCount();
    
    /**
     * Gets information on an animal dependent on where in the list they are
     * 
     * @param row the row value
     * @param column the column value
     * @return the animal column value
     */
    abstract Object getValueAt(int row, int column);
    
    /**
     * Gets the column name dependent on the value of the column
     * 
     * @param column the column value
     * @return a string value representing what the column value is
     */
    abstract String getColumnName(int column);
}
