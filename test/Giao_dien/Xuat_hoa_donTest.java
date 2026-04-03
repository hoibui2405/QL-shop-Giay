/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Giao_dien;

import javax.swing.JTable;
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
public class Xuat_hoa_donTest {
    
    public Xuat_hoa_donTest() {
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
     * Test of exportExcel method, of class Xuat_hoa_don.
     */
    @Test
    public void testExportExcel() {
        System.out.println("exportExcel");
        JTable table = null;
        Xuat_hoa_don instance = null;
        instance.exportExcel(table);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class Xuat_hoa_don.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Xuat_hoa_don.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectmahd method, of class Xuat_hoa_don.
     */
    @Test
    public void testSelectmahd() {
        System.out.println("selectmahd");
        Xuat_hoa_don instance = null;
        int expResult = 0;
        int result = instance.selectmahd();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
