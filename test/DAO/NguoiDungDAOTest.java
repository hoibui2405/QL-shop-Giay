/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package DAO;

import MODEL.NGUOIDUNG;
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
public class NguoiDungDAOTest {
    
    public NguoiDungDAOTest() {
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
     * Test of insert method, of class NguoiDungDAO.
     */
    @Test
    public void testInsert() {
        System.out.println("insert");
        NGUOIDUNG entity = null;
        NguoiDungDAO instance = new NguoiDungDAO();
        instance.insert(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of update method, of class NguoiDungDAO.
     */
    @Test
    public void testUpdate() {
        System.out.println("update");
        NGUOIDUNG entity = null;
        NguoiDungDAO instance = new NguoiDungDAO();
        instance.update(entity);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of delete method, of class NguoiDungDAO.
     */
    @Test
    public void testDelete() {
        System.out.println("delete");
        String id = "";
        NguoiDungDAO instance = new NguoiDungDAO();
        instance.delete(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectById method, of class NguoiDungDAO.
     */
    @Test
    public void testSelectById() {
        System.out.println("selectById");
        String id = "";
        NguoiDungDAO instance = new NguoiDungDAO();
        NGUOIDUNG expResult = null;
        NGUOIDUNG result = instance.selectById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectAll method, of class NguoiDungDAO.
     */
    @Test
    public void testSelectAll() {
        System.out.println("selectAll");
        NguoiDungDAO instance = new NguoiDungDAO();
        List<NGUOIDUNG> expResult = null;
        List<NGUOIDUNG> result = instance.selectAll();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of selectBySql method, of class NguoiDungDAO.
     */
    @Test
    public void testSelectBySql() {
        System.out.println("selectBySql");
        String sql = "";
        Object[] args = null;
        NguoiDungDAO instance = new NguoiDungDAO();
        List<NGUOIDUNG> expResult = null;
        List<NGUOIDUNG> result = instance.selectBySql(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
