package ng.ourchemo.services;

import ng.ourchemo.exception.AuthenticationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class AuthServiceTest {

    @Test
    public void testThatLoginNeedsAUser() {
        AuthService authService = new AuthService(null, null);

        try {
            authService.login(null);
            fail("Expected an authentication exception.");
        } catch (AuthenticationException exception) {
            assertEquals("Invalid username or password.", exception.getMessage());
        }
    }
}
