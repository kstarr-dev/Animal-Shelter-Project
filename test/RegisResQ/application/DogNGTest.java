/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package RegisResQ.application;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 *
 * @author Kyle Starr
 */
public class DogNGTest {
    
    public DogNGTest() {
    }

//    @BeforeClass
//    public static void setUpClass() throws Exception {
//    }
//
//    @AfterClass
//    public static void tearDownClass() throws Exception {
//    }

    @Test
    public void testValidate() {
        Boolean result;
        Dog d = new Dog();
        
        result = d.validate();
        assertFalse(result);
        
        d.setName("Rover");
        result = d.validate();
        assertFalse(result);
        
        d.setBreed("Golden Retriever");
        result = d.validate();
        assertFalse(result);
        
        d.setSterilized(true);
        result = d.validate();
        assertFalse(result);
        
        d.setSterilized(false);
        result = d.validate();
        assertFalse(result);
        
        d.setDateArrived("2022-13-34");
        result = d.validate();
        assertFalse(result);
        
        d.setDateArrived("06-07");
        result = d.validate();
        assertFalse(result);
        
        d.setDateArrived(null);
        result = d.validate();
        assertFalse(result);
        
        d.setDateArrived("");
        result = d.validate();
        assertFalse(result);
        
        d.setDateArrived("2022-07-13");
        result = d.validate();
        assertTrue(result);
    }
    
}
