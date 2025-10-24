/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RegisResQ.application;

/**
 *
 * @author Kyle Starr
 */
public class Cat extends Animal {
    /**
     * Default constructor
     */
    public Cat() {
        super();
        super.species = "Cat";
        super.breed = null;
        super.name = null;
        super.sterilized = false;
        super.dateArrived = null;
    }
    
    /**
     * Parameter constructor 
     * 
     * @param breed - animal's breed
     * @param name - animal's name
     * @param sterilized - whether the animal is sterilized or not
     * @param date - the date the animal arrived
     */
    public Cat(String breed, String name, boolean sterilized, String date) {
        super.species = "Cat";
        super.breed = breed;
        super.name = name;
        super.sterilized = sterilized;
        super.dateArrived = date;
    }
}
