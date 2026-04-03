/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package HELPER;

import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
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
public class XImageTest {
    
    public XImageTest() {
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
     * Test of getAppIcon method, of class XImage.
     */
    @Test
    public void testGetAppIcon() {
        System.out.println("getAppIcon");
        Image expResult = null;
        Image result = XImage.getAppIcon();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of save method, of class XImage.
     */
    @Test
    public void testSave() {
        System.out.println("save");
        File src = null;
        XImage.save(src);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of read method, of class XImage.
     */
    @Test
    public void testRead() {
        System.out.println("read");
        String fileName = "";
        ImageIcon expResult = null;
        ImageIcon result = XImage.read(fileName);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of readAndResize method, of class XImage.
     */
    @Test
    public void testReadAndResize() throws Exception {
        System.out.println("readAndResize");
        JComponent container = null;
        String fileName = "";
        ImageIcon expResult = null;
        ImageIcon result = XImage.readAndResize(container, fileName);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of resize method, of class XImage.
     */
    @Test
    public void testResize() throws Exception {
        System.out.println("resize");
        JComponent container = null;
        String path = "";
        ImageIcon expResult = null;
        ImageIcon result = XImage.resize(container, path);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setDefaultImage method, of class XImage.
     */
    @Test
    public void testSetDefaultImage() throws Exception {
        System.out.println("setDefaultImage");
        JLabel container = null;
        XImage.setDefaultImage(container);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getFileName method, of class XImage.
     */
    @Test
    public void testGetFileName() {
        System.out.println("getFileName");
        JLabel label = null;
        String expResult = "";
        String result = XImage.getFileName(label);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of logoff method, of class XImage.
     */
    @Test
    public void testLogoff() {
        System.out.println("logoff");
        XImage.logoff();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
