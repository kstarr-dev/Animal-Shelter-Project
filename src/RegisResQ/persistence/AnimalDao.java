/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.persistence;
import RegisResQ.application.*;
import java.sql.*;
import java.util.*;

/**
 *
 * @author Kyle Starr
 */
public class AnimalDao implements Dao<Animal> {
    private List<Animal> animals = new ArrayList<>();
    private Connection connection;
    private Statement statement;
    private ResultSet result;
    
    /**
     * Default constructor, establishes a connection to the MySQL server
     */
    public AnimalDao() {
        // Establish connection to the MySQL server
            try {
                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/animals","cs444","p@sswordCS444");
                statement = connection.createStatement();
            } catch (SQLException e) {
                System.err.print(e);
            }
    }
    
    /**
     * Get all the animals in the database
     * 
     * @return a list containing all of the animals
     */
    @Override
    public List<Animal> getAll() {
        boolean isSterilized = false;
        try {
            // Exceute a select SQL command on the adoptable pets table in 
            // the animals database
            result = statement.executeQuery("select * from adoptable_pets");
                
            // Iterate through all rows and print the values from each
            while(result.next()) {
                if (result.getString(4).equals("1")) {
                    isSterilized = true;
                }
                if (result.getString(1).equalsIgnoreCase("cat")) {
                    Cat cat = new Cat(result.getString(2), result.getString(3), 
                    isSterilized, result.getString(5));
                    animals.add(cat);
                }
                else if (result.getString(1).equalsIgnoreCase("dog")) {
                    Dog dog = new Dog(result.getString(2), result.getString(3), 
                    isSterilized, result.getString(5));
                    animals.add(dog);
                }
                
                System.out.println(result.getString(1) + " " + result.getString(2)
                    + " " + result.getString(3) + " " + result.getString(4)
                        + " " + result.getString(5));
            }
        } catch (SQLException e) {
            System.err.print(e);
        }
        return animals;
    }
    
    /**
     * Adds an animal to the database
     * 
     * @param item the list of animals
     * @return true if the animal was successfully added, false if not
     */
    @Override
    public Boolean add(Animal item) {
        boolean isAdded = false;
        
        try {        
            String sql = "insert into adoptable_pets (type, breed, name, "
                    + "sterilized, arrived) values (?, ?, ?, ?, ?);";
            
            PreparedStatement addStatement = connection.prepareStatement(sql);
            
            addStatement.setString(1, item.getSpecies());
            addStatement.setString(2, item.getBreed());
            addStatement.setString(3, item.getName());
            addStatement.setBoolean(4, item.getSterilized());
            addStatement.setString(5, item.getDateArrived());
            
            int i = addStatement.executeUpdate();
            
            addStatement.close();
            
            if (i > 0) {
                System.out.println("ROW INSERTED");
                isAdded = true;
            }
            else {
                System.out.println("ROW NOT INSERTED");
            }
        } catch (SQLException e) {
            System.err.print(e);
        }
        return isAdded;
    }
    
    /**
     * Updates the animal list in the database
     * 
     * @param item the list of animals
     * @return true if the list was successfully updated, false if not
     */
    @Override
    public Boolean update(Animal item) {
        boolean wasUpdated = false;
        
        try {
            
            String sql = "update adoptable_pets set type = ?, breed = ?, "
                    + "sterilized = ?, arrived = ? where name = ?;";
            
            PreparedStatement updateStatement = connection.prepareStatement(sql);
            
            updateStatement.setString(1, item.getSpecies());
            updateStatement.setString(2, item.getBreed());
            updateStatement.setBoolean(3, item.getSterilized());
            updateStatement.setString(4, item.getDateArrived());
            updateStatement.setString(5, item.getName());
            
            int i = updateStatement.executeUpdate();
            
            updateStatement.close();
            
            if (i > 0) {
                System.out.println("ROW UPDATED");
                wasUpdated = true;
            }
            else {
                System.out.println("ROW NOT UPDATED");
            }
        } catch (SQLException e) {
            System.err.print(e);
        }
        return wasUpdated;
    }
    
    /**
     * Delete an animal from the database
     * 
     * @param item the list of animals
     * @return true if the animal was successfully deleted, false if not
     */
    @Override
    public Boolean delete(Animal item) {
        boolean isDeleted = false;
        
        try {
            String sql = "delete from adoptable_pets where name = ?;";
            
            PreparedStatement deleteStatement = connection.prepareStatement(sql);
            
            deleteStatement.setString(1, item.getName());
            
            int i = deleteStatement.executeUpdate();
            
            deleteStatement.close();
            
            if (i > 0) {
                System.out.println("ROW DELETED");
                isDeleted = true;
            }
            else {
                System.out.println("ROW NOT DELETED");
            }
        } catch (SQLException e) {
            System.err.print(e);
        }
        return isDeleted;
    }
}
