/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package DAO;

import MODEL.KHACHHANG;
import MODEL.SANPHAM;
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
public class SanPhamDAOTest {
    
    public SanPhamDAOTest() {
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
     * Test of insert method, of class SanPhamDAO.
     */
    @Test
    public void testInsert() {
        System.out.println("insert");
        SANPHAM entity = null;
        SanPhamDAO instance = new SanPhamDAO();
        instance.insert(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class SanPhamDAO.
     */
    @Test
    public void testUpdate_SANPHAM() {
        System.out.println("update");
        SANPHAM entity = null;
        SanPhamDAO instance = new SanPhamDAO();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class SanPhamDAO.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        String id = "";
        SanPhamDAO instance = new SanPhamDAO();
        instance.delete(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectById method, of class SanPhamDAO.
     */
    @Test
    public void testSelectById() {
        System.out.println("selectById");
        String id = "";
        SanPhamDAO instance = new SanPhamDAO();
        SANPHAM expResult = null;
        SANPHAM result = instance.selectById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class SanPhamDAO.
     */
    @Test
    public void testSelectAll_0args() {
        System.out.println("selectAll");
        SanPhamDAO instance = new SanPhamDAO();
        List<SANPHAM> expResult = null;
        List<SANPHAM> result = instance.selectAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectBySql method, of class SanPhamDAO.
     */
    @Test
    public void testSelectBySql() {
        System.out.println("selectBySql");
        String sql = "";
        Object[] args = null;
        SanPhamDAO instance = new SanPhamDAO();
        List<SANPHAM> expResult = null;
        List<SANPHAM> result = instance.selectBySql(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectByKeyword method, of class SanPhamDAO.
     */
    @Test
    public void testSelectByKeyword() {
        System.out.println("selectByKeyword");
        String keyword = "";
        SanPhamDAO instance = new SanPhamDAO();
        List<SANPHAM> expResult = null;
        List<SANPHAM> result = instance.selectByKeyword(keyword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class SanPhamDAO.
     */
    @Test
    public void testUpdate_KHACHHANG() {
        System.out.println("update");
        KHACHHANG HD = null;
        SanPhamDAO instance = new SanPhamDAO();
        instance.update(HD);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class SanPhamDAO.
     */
    @Test
    public void testSelectAll_String() {
        System.out.println("selectAll");
        String DC = "";
        SanPhamDAO instance = new SanPhamDAO();
        KHACHHANG expResult = null;
        KHACHHANG result = instance.selectAll(DC);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
