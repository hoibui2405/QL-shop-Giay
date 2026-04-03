/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package HELPER;

import java.util.Date;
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
public class DateHelperTest {
    
    public DateHelperTest() {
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
     * Test of toDate method, of class DateHelper.
     */
    @Test
    public void testToDate() {
        System.out.println("toDate");
        String date = "";
        String[] pattern = null;
        Date expResult = null;
        Date result = DateHelper.toDate(date, pattern);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class DateHelper.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Date date = null;
        String[] pattern = null;
        String expResult = "";
        String result = DateHelper.toString(date, pattern);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of now method, of class DateHelper.
     */
    @Test
    public void testNow() {
        System.out.println("now");
        Date expResult = null;
        Date result = DateHelper.now();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addDays method, of class DateHelper.
     */
    @Test
    public void testAddDays() {
        System.out.println("addDays");
        Date date = null;
        int days = 0;
        Date expResult = null;
        Date result = DateHelper.addDays(date, days);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of add method, of class DateHelper.
     */
    @Test
    public void testAdd() {
        System.out.println("add");
        int days = 0;
        Date expResult = null;
        Date result = DateHelper.add(days);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
