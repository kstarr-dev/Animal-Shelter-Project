/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package RegisResQ.persistence;
import java.util.*;

/**
 *
 * @author Kyle Starr
 */
public interface Dao<T> {
    
    /**
     * Get all the items in the database
     * 
     * @return a list of all items
     */
    List<T> getAll();
    
    /**
     * Add an item to the database
     * 
     * @param item - the list type being used
     * @return true if the item was added successfully, false if not
     */
    Boolean add(T item);
    
    /**
     * Update the items in the database
     * 
     * @param item - the list type being used
     * @return true if the update was successful, false if not
     */
    Boolean update(T item);
    
    /**
     * Delete an item from the database
     * 
     * @param item - the list type being used
     * @return true if the item was deleted successfully, false if not
     */
    Boolean delete(T item);
}
