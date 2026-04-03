/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package DAO;

import MODEL.KHACHHANG;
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
public class KhachHangDAOTest {
    
    public KhachHangDAOTest() {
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
     * Test of insert method, of class KhachHangDAO.
     */
    @Test
    public void testInsert() {
        System.out.println("insert");
        KHACHHANG entity = null;
        KhachHangDAO instance = new KhachHangDAO();
        instance.insert(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class KhachHangDAO.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        KHACHHANG entity = null;
        KhachHangDAO instance = new KhachHangDAO();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class KhachHangDAO.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        String id = "";
        KhachHangDAO instance = new KhachHangDAO();
        instance.delete(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectById method, of class KhachHangDAO.
     */
    @Test
    public void testSelectById() {
        System.out.println("selectById");
        String id = "";
        KhachHangDAO instance = new KhachHangDAO();
        KHACHHANG expResult = null;
        KHACHHANG result = instance.selectById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class KhachHangDAO.
     */
    @Test
    public void testSelectAll() {
        System.out.println("selectAll");
        KhachHangDAO instance = new KhachHangDAO();
        List<KHACHHANG> expResult = null;
        List<KHACHHANG> result = instance.selectAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectBySql method, of class KhachHangDAO.
     */
    @Test
    public void testSelectBySql() {
        System.out.println("selectBySql");
        String sql = "";
        Object[] args = null;
        KhachHangDAO instance = new KhachHangDAO();
        List<KHACHHANG> expResult = null;
        List<KHACHHANG> result = instance.selectBySql(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectByKeyword method, of class KhachHangDAO.
     */
    @Test
    public void testSelectByKeyword() {
        System.out.println("selectByKeyword");
        String keyword = "";
        KhachHangDAO instance = new KhachHangDAO();
        List<KHACHHANG> expResult = null;
        List<KHACHHANG> result = instance.selectByKeyword(keyword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
