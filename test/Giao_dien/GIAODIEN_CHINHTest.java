/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Giao_dien;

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
public class GIAODIEN_CHINHTest {
    
    public GIAODIEN_CHINHTest() {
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
     * Test of main method, of class GIAODIEN_CHINH.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        GIAODIEN_CHINH.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of logoff method, of class GIAODIEN_CHINH.
     */
    @Test
    public void testLogoff() {
        System.out.println("logoff");
        GIAODIEN_CHINH instance = new GIAODIEN_CHINH();
        instance.logoff();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
