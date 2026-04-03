/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package MODEL;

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
public class CHITIETHOADONTest {
    
    public CHITIETHOADONTest() {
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
     * Test of getMAHD method, of class CHITIETHOADON.
     */
    @Test
    public void testGetMAHD() {
        System.out.println("getMAHD");
        CHITIETHOADON instance = new CHITIETHOADON();
        int expResult = 0;
        int result = instance.getMAHD();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setMAHD method, of class CHITIETHOADON.
     */
    @Test
    public void testSetMAHD() {
        System.out.println("setMAHD");
        int MAHD = 0;
        CHITIETHOADON instance = new CHITIETHOADON();
        instance.setMAHD(MAHD);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getMASP method, of class CHITIETHOADON.
     */
    @Test
    public void testGetMASP() {
        System.out.println("getMASP");
        CHITIETHOADON instance = new CHITIETHOADON();
        String expResult = "";
        String result = instance.getMASP();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setMASP method, of class CHITIETHOADON.
     */
    @Test
    public void testSetMASP() {
        System.out.println("setMASP");
        String MASP = "";
        CHITIETHOADON instance = new CHITIETHOADON();
        instance.setMASP(MASP);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNGAYBAN method, of class CHITIETHOADON.
     */
    @Test
    public void testGetNGAYBAN() {
        System.out.println("getNGAYBAN");
        CHITIETHOADON instance = new CHITIETHOADON();
        String expResult = "";
        String result = instance.getNGAYBAN();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setNGAYBAN method, of class CHITIETHOADON.
     */
    @Test
    public void testSetNGAYBAN() {
        System.out.println("setNGAYBAN");
        String NGAYBAN = "";
        CHITIETHOADON instance = new CHITIETHOADON();
        instance.setNGAYBAN(NGAYBAN);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
