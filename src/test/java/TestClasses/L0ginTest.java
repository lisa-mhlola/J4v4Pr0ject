/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestClasses;

import com.mycompany.l0gin.L0gin;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class L0ginTest {


    @Test
    public void testUsernameCorrectlyFormatted() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username successfully captured.\nPassword successfully captured.\nCell number successfully captured.",
                     l0gin.registerUser());
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username is not correctly formatted; please ensure that your username " +
                     "contains an underscore and is no more than five characters in length.",
                     l0gin.registerUser());
    }

    @Test
    public void testPasswordMeetsComplexity() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username successfully captured.\nPassword successfully captured.\nCell number successfully captured.",
                     l0gin.registerUser());
    }

    @Test
    public void testPasswordDoesNotMeetComplexity() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "password", "+27838968976");
        assertEquals("Password is not correctly formatted; please ensure that the password " +
                     "contains at least eight characters, a capital letter, a number, and a special character.",
                     l0gin.registerUser());
    }

    @Test
    public void testCellPhoneCorrectlyFormatted() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username successfully captured.\nPassword successfully captured.\nCell number successfully captured.",
                     l0gin.registerUser());
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertEquals("Cell number is incorrectly formatted or does not contain an international " +
                     "code; please correct the number and try again.",
                     l0gin.registerUser());
    }

    public void testLoginSuccessful() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(l0gin.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(l0gin.loginUser("wrongUser", "wrongPass"));
    }

    @Test
    public void testCheckUserNameTrue() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(l0gin.checkUserName());
    }

    @Test
    public void testCheckUserNameFalse() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(l0gin.checkUserName());
    }

    @Test
    public void testPasswordComplexityTrue() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(l0gin.checkPasswordComplexity());
    }

    @Test
    public void testPasswordComplexityFalse() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "password", "+27838968976");
        assertFalse(l0gin.checkPasswordComplexity());
    }

    @Test
    public void testCellPhoneTrue() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(l0gin.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneFalse() {
        L0gin l0gin = new L0gin("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertFalse(l0gin.checkCellPhoneNumber());
    }

    private void assertFalse(boolean l0ginUser) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}