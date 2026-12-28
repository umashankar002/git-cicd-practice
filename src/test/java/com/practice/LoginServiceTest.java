package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {

    private final LoginService loginService = new LoginService();

    @Test
    void loginShouldReturnTrueWhenCredentialsArePresent() {
        assertTrue(loginService.login("admin", "admin123"));
    }

    @Test
    void loginShouldReturnFalseWhenUsernameIsNull() {
        assertFalse(loginService.login(null, "admin123"));
    }

    @Test
    void loginShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(loginService.login("admin", null));
    }
}
