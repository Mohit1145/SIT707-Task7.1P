package web.service;

import static org.junit.Assert.*;

import org.junit.Test;

public class LoginServiceUnitTest {

    @Test
    public void testLoginSuccessWithValidCredentials() {
        assertTrue(LoginService.login("ahsan", "ahsan_pass", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithWrongUsername() {
        assertFalse(LoginService.login("wronguser", "ahsan_pass", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithWrongPassword() {
        assertFalse(LoginService.login("ahsan", "wrongpass", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithWrongDob() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", "2000-10-10"));
    }

    @Test
    public void testLoginFailsWithNullUsername() {
        assertFalse(LoginService.login(null, "ahsan_pass", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithNullPassword() {
        assertFalse(LoginService.login("ahsan", null, "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithNullDob() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", null));
    }

    @Test
    public void testLoginFailsWithEmptyUsername() {
        assertFalse(LoginService.login("", "ahsan_pass", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithEmptyPassword() {
        assertFalse(LoginService.login("ahsan", "", "1995-01-01"));
    }

    @Test
    public void testLoginFailsWithEmptyDob() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", ""));
    }

    @Test
    public void testLoginFailsWithSpacesOnlyValues() {
        assertFalse(LoginService.login("   ", "   ", "   "));
    }

    @Test
    public void testLoginFailsWithInvalidDateFormat() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", "01-01-1995"));
    }

    @Test
    public void testLoginFailsWithImpossibleDate() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", "2024-02-30"));
    }

    @Test
    public void testLoginFailsWithFutureDate() {
        assertFalse(LoginService.login("ahsan", "ahsan_pass", "2099-01-01"));
    }

    @Test
    public void testLoginAcceptsTrimmedUsernameAndPassword() {
        assertTrue(LoginService.login(" ahsan ", " ahsan_pass ", "1995-01-01"));
    }
}