/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package DAO;

import MODEL.HOADON;
import java.util.List;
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
public class HoaDonDAOTest {
    
    public HoaDonDAOTest() {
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
     * Test of selectmahd method, of class HoaDonDAO.
     */
    @Test
    public void testSelectmahd() {
        System.out.println("selectmahd");
        HoaDonDAO instance = new HoaDonDAO();
        List<HOADON> expResult = null;
        List<HOADON> result = instance.selectmahd();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of insert method, of class HoaDonDAO.
     */
    @Test
    public void testInsert() {
        System.out.println("insert");
        HOADON entity = null;
        HoaDonDAO instance = new HoaDonDAO();
        instance.insert(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class HoaDonDAO.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        HOADON entity = null;
        HoaDonDAO instance = new HoaDonDAO();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class HoaDonDAO.
     */
    @Test
    public void testSelectAll() {
        System.out.println("selectAll");
        HoaDonDAO instance = new HoaDonDAO();
        List<HOADON> expResult = null;
        List<HOADON> result = instance.selectAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectBySql method, of class HoaDonDAO.
     */
    @Test
    public void testSelectBySql() {
        System.out.println("selectBySql");
        String sql = "";
        Object[] args = null;
        HoaDonDAO instance = new HoaDonDAO();
        List<HOADON> expResult = null;
        List<HOADON> result = instance.selectBySql(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class HoaDonDAO.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        Integer id = null;
        HoaDonDAO instance = new HoaDonDAO();
        instance.delete(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectById method, of class HoaDonDAO.
     */
    @Test
    public void testSelectById() {
        System.out.println("selectById");
        Integer id = null;
        HoaDonDAO instance = new HoaDonDAO();
        HOADON expResult = null;
        HOADON result = instance.selectById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
