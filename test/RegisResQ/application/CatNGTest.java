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
public class CatNGTest {
    
    public CatNGTest() {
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
        Cat c = new Cat();
        
        result = c.validate();
        assertFalse(result);
        
        c.setName("Luna");
        result = c.validate();
        assertFalse(result);
        
        c.setBreed("American Shorthair");
        result = c.validate();
        assertFalse(result);
        
        c.setSterilized(true);
        result = c.validate();
        assertFalse(result);
        
        c.setSterilized(false);
        result = c.validate();
        assertFalse(result);
        
        c.setDateArrived("2022-15-41");
        result = c.validate();
        assertFalse(result);
        
        c.setDateArrived("12-19");
        result = c.validate();
        assertFalse(result);
        
        c.setDateArrived(null);
        result = c.validate();
        assertFalse(result);
        
        c.setDateArrived("");
        result = c.validate();
        assertFalse(result);
        
        c.setDateArrived("2022-08-30");
        result = c.validate();
        assertTrue(result);
    }
    
}
