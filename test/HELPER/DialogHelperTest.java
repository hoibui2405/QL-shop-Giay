/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package HELPER;

import java.awt.Component;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Admin
 */
public class DialogHelperTest {
    
    public DialogHelperTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of alert method, of class DialogHelper.
     */
    @Test
    public void testAlert() {
        System.out.println("alert");
        Component parent = null;
        String message = "";
        DialogHelper.alert(parent, message);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of confirm method, of class DialogHelper.
     */
    @Test
    public void testConfirm() {
        System.out.println("confirm");
        Component parent = null;
        String message = "";
        boolean expResult = false;
        boolean result = DialogHelper.confirm(parent, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of prompt method, of class DialogHelper.
     */
    @Test
    public void testPrompt() {
        System.out.println("prompt");
        Component parent = null;
        String message = "";
        String expResult = "";
        String result = DialogHelper.prompt(parent, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
