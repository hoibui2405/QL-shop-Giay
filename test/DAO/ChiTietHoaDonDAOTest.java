/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package DAO;

import MODEL.CHITIETHOADON;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Admin
 */
public class ChiTietHoaDonDAOTest {
    
    public ChiTietHoaDonDAOTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of insert method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testInsert() {
        System.out.println("insert");
        CHITIETHOADON entity = null;
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        instance.insert(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        CHITIETHOADON entity = null;
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        String id = "";
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        instance.delete(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectById method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testSelectById() {
        System.out.println("selectById");
        String id = "";
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        CHITIETHOADON expResult = null;
        CHITIETHOADON result = instance.selectById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testSelectAll() {
        System.out.println("selectAll");
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        List<CHITIETHOADON> expResult = null;
        List<CHITIETHOADON> result = instance.selectAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectBySql method, of class ChiTietHoaDonDAO.
     */
    @Test
    public void testSelectBySql() {
        System.out.println("selectBySql");
        String sql = "";
        Object[] args = null;
        ChiTietHoaDonDAO instance = new ChiTietHoaDonDAO();
        List<CHITIETHOADON> expResult = null;
        List<CHITIETHOADON> result = instance.selectBySql(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
