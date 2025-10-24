/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import RegisResQ.application.*;
import RegisResQ.persistence.*;
import RegisResQ.presentation.*;
/**
 *
 * @author Kyle Starr
 */
public class RegisResQ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        AnimalDao dao = new AnimalDao();
        
        //System.out.println(dao.getAll());
        //dao.getAll();
        
        // Boots up the user interface
        new MainUI().setVisible(true);
    }
}
