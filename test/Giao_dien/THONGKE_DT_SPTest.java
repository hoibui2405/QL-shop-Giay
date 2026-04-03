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
public class THONGKE_DT_SPTest {
    
    public THONGKE_DT_SPTest() {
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
     * Test of exportExcel method, of class THONGKE_DT_SP.
     */
    @Test
    public void testExportExcel() {
        System.out.println("exportExcel");
        JTable table = null;
        THONGKE_DT_SP instance = null;
        instance.exportExcel(table);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class THONGKE_DT_SP.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        THONGKE_DT_SP.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fillTableDoanhThu method, of class THONGKE_DT_SP.
     */
    @Test
    public void testFillTableDoanhThu() {
        System.out.println("fillTableDoanhThu");
        THONGKE_DT_SP instance = null;
        instance.fillTableDoanhThu();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
