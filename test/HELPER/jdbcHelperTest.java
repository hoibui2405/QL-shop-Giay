/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package HELPER;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
public class jdbcHelperTest {
    
    public jdbcHelperTest() {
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
     * Test of preparedStatement method, of class jdbcHelper.
     */
    @Test
    public void testPreparedStatement() throws Exception {
        System.out.println("preparedStatement");
        String sql = "";
        Object[] args = null;
        PreparedStatement expResult = null;
        PreparedStatement result = jdbcHelper.preparedStatement(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of executeUpdate method, of class jdbcHelper.
     */
    @Test
    public void testExecuteUpdate() {
        System.out.println("executeUpdate");
        String sql = "";
        Object[] args = null;
        jdbcHelper.executeUpdate(sql, args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of executeQuery method, of class jdbcHelper.
     */
    @Test
    public void testExecuteQuery() {
        System.out.println("executeQuery");
        String sql = "";
        Object[] args = null;
        ResultSet expResult = null;
        ResultSet result = jdbcHelper.executeQuery(sql, args);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
