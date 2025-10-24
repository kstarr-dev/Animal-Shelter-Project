/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.application;

/**
 *
 * @author Kyle Starr
 */
public class Dog extends Animal {
    /**
     * Default constructor
     */
    public Dog() {
        super();
        species = "Dog";
        setBreed(null);
        setName(null);
        setSterilized(false);
        setDateArrived("");
    }
    
    /**
     * Parameter constructor 
     * 
     * @param breed - animal's breed
     * @param name - animal's name
     * @param sterilized - is the animal sterilized
     * @param date - date the animal arrived
     */
    public Dog(String breed, String name, boolean sterilized, String date) {
        super();
        species = "Dog";
        setBreed(breed);
        setName(name);
        setSterilized(sterilized);
        setDateArrived(date);
    }
}
