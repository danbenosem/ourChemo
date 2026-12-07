package ng.ourchemo.services;

import ng.ourchemo.exception.AuthenticationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthServiceTest {

    @Test
    public void testThatLoginNeedsAUser() {
        AuthService authService = new AuthService(null);
        String message = "";

        try {
            authService.login(null);
        } catch (AuthenticationException exception) {
            message = exception.getMessage();
        }

        assertEquals("Invalid username or password.", message);
    }
}
