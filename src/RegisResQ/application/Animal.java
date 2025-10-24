/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.application;

import java.util.regex.Pattern;

/**
 *
 * @author Kyle Starr
 */
public abstract class Animal {
    protected String species;
    protected String breed;
    protected String name;
    protected boolean sterilized;
    protected String dateArrived;
    
    /**
     * Default constructor
     */
    public Animal() {
        breed = "";
        name = "";
        sterilized = false;
        dateArrived = "";
    }
    
    /**
     * Constructor with initializing parameters
     * 
     * @param breed - the animal's breed
     * @param name - the animal's name
     * @param sterilized - whether the animal is sterilized or not
     * @param date - the date the animal arrived 
     */
    public Animal(String breed, String name, boolean sterilized, String date) {
        this.breed = breed;
        this.name = name;
        this.sterilized = sterilized;
        this.dateArrived = date;
    }
    
    /**
     * Get the animal's species
     * 
     * @return the species of the animal
     */
    public String getSpecies() {
        return species;
    }
    
    /**
     * Set the breed of the animal
     * 
     * @param breed - the animal's breed
     */
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    /**
     * Get the animal's breed
     * 
     * @return the breed of the animal
     */
    public String getBreed() {
        return breed;
    }
    
    /**
     * Set the name of the animal
     * 
     * @param name - the animal's name
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Get the name of the animal
     * 
     * @return the name of the animal
     */
    public String getName() {
        return name;
    }
    
    /**
     * Set the sterilization value of the animal
     * 
     * @param sterilized - a boolean value for if the animal has been sterilized
     */
    public void setSterilized(boolean sterilized) {
        this.sterilized = sterilized;
    }
    
    /**
     * Get the sterilization value of the animal
     * 
     * @return the sterilization value for the animal
     */
    public boolean getSterilized() {
        return sterilized;
    }
    
    /**
     * Set the animal's arrival date
     * 
     * @param dateArrived - the date the animal arrived 
     */
    public void setDateArrived(String dateArrived) {
        this.dateArrived = dateArrived;
    }
    
    /**
     * Get the animal's arrival date
     * 
     * @return the date the animal arrived 
     */
    public String getDateArrived() {
        return dateArrived;
    }
    
    /**
     * Determine whether to validate the animal's information based on a series
     * of tests
     * 
     * @return true if the information is valid, false if not
     */
    public boolean validate() {
        // String for all arrival dates of animals in YYYY-MM-DD format
        String dateFormat = "^\\d{4}\\-(0[1-9]|1[012])\\-(0[1-9]|[12][0-9]|3[01])$";
        boolean isValid = true;
        
        if (species == null || species.isEmpty())
            return false;
        if (name == null || name.isEmpty())
            return false;
        if (breed == null || breed.isEmpty())
            return false;
        if (dateArrived == null || dateArrived.isEmpty())
            return false;
        
        
        if (!Pattern.matches(dateFormat, dateArrived))
            isValid = false;
        
        String str[] = dateArrived.split("-");
        
        // If the length of the string array is not 3, it means date's format
        // is incorrect
        if (str.length != 3)
            return false;
        
        int day = Integer.parseInt(str[2]);
        int month = Integer.parseInt(str[1]);
        int year = Integer.parseInt(str[0]);
        
        boolean isLeapYear = (year % 4 == 0 
                && year % 100 != 0 && year % 400 == 0);
        
        if (month < 1 || month > 12 || day < 1 || day > 31)
            return false;
        
        if (month == 2) {
            if (isLeapYear && day <= 29)
                return true;
            else if (!isLeapYear && day <= 28)
                return true;
            else
                return false;
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            if (day > 30)
                return false;
        }
        else {
            return true;
        }
        
        
        return isValid;
    }
    
    /**
     * A string representation of all the attributes of the animal
     * 
     * @return string representation of animal's attributes and information
     */
    @Override
    public String toString() {
        return "Species: " + species + "\nBreed: " + breed + "\nName: " + name
                + "\nSterilized: " + sterilized + "\nDate Arrived: " + 
                dateArrived;
    }
}
