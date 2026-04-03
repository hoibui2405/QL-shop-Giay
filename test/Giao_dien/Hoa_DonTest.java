/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Giao_dien;

import MODEL.KHACHHANG;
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
public class Hoa_DonTest {
    
    public Hoa_DonTest() {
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
     * Test of init method, of class Hoa_Don.
     */
    @Test
    public void testInit() {
        System.out.println("init");
        Hoa_Don instance = null;
        instance.init();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of load method, of class Hoa_Don.
     */
    @Test
    public void testLoad() {
        System.out.println("load");
        Hoa_Don instance = null;
        instance.load();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of exportExcel method, of class Hoa_Don.
     */
    @Test
    public void testExportExcel() {
        System.out.println("exportExcel");
        JTable table = null;
        Hoa_Don instance = null;
        instance.exportExcel(table);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class Hoa_Don.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Hoa_Don.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setForm method, of class Hoa_Don.
     */
    @Test
    public void testSetForm() {
        System.out.println("setForm");
        KHACHHANG KH = null;
        Hoa_Don instance = null;
        instance.setForm(KH);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getForm method, of class Hoa_Don.
     */
    @Test
    public void testGetForm() {
        System.out.println("getForm");
        Hoa_Don instance = null;
        KHACHHANG expResult = null;
        KHACHHANG result = instance.getForm();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fillTable method, of class Hoa_Don.
     */
    @Test
    public void testFillTable() {
        System.out.println("fillTable");
        Hoa_Don instance = null;
        instance.fillTable();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of Validation method, of class Hoa_Don.
     */
    @Test
    public void testValidation() {
        System.out.println("Validation");
        Hoa_Don instance = null;
        boolean expResult = false;
        boolean result = instance.Validation();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of edit method, of class Hoa_Don.
     */
    @Test
    public void testEdit() {
        System.out.println("edit");
        Hoa_Don instance = null;
        instance.edit();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class Hoa_Don.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        Hoa_Don instance = null;
        instance.update();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class Hoa_Don.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        Hoa_Don instance = null;
        instance.delete();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of updateStatus method, of class Hoa_Don.
     */
    @Test
    public void testUpdateStatus() {
        System.out.println("updateStatus");
        Hoa_Don instance = null;
        instance.updateStatus();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
