package ng.ourchemo.services;

import ng.ourchemo.data.models.User;
import ng.ourchemo.data.repositories.UserRepository;
import ng.ourchemo.dto.LoginResponse;
import ng.ourchemo.exception.AuthenticationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthServiceTest {

    private UserRepository userRepository;
    private AuthService authService;

    @BeforeEach
    public void setUp() {
        userRepository = new TestUserRepository();
        authService = new AuthService(userRepository);

        User savedUser = new User();
        savedUser.setId("user-1");
        savedUser.setUsername("staff");
        savedUser.setEmail("staff@example.com");
        savedUser.setPassword("staff123");
        savedUser.setFullName("Pharmacy Staff");
        userRepository.save(savedUser);
    }

    @Test
    public void testThatUserCanLoginWithEmailAndPassword() {
        User request = new User();
        request.setEmail("staff@example.com");
        request.setPassword("staff123");

        LoginResponse response = authService.login(request);

        assertEquals("user-1", response.getUserId());
        assertEquals("staff", response.getUsername());
        assertEquals("Login successful.", response.getMessage());
    }

    @Test
    public void testThatLoginFailsWithWrongPassword() {
        User request = new User();
        request.setEmail("staff@example.com");
        request.setPassword("wrong-password");

        assertEquals("Invalid email or password.", getErrorMessage(request));
    }

    @Test
    public void testThatLoginFailsWhenEmailDoesNotExist() {
        User request = new User();
        request.setEmail("missing@example.com");
        request.setPassword("staff123");

        assertEquals("Invalid email or password.", getErrorMessage(request));
    }

    private String getErrorMessage(User request) {
        String message = "";

        try {
            authService.login(request);
        } catch (AuthenticationException exception) {
            message = exception.getMessage();
        }

        return message;
    }
}

class TestUserRepository implements UserRepository {

    private ArrayList<User> users = new ArrayList<User>();

    @Override
    public User save(User user) {
        users.add(user);
        return user;
    }

    @Override
    public long count() {
        return users.size();
    }

    @Override
    public User findUserById(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                return users.get(i);
            }
        }

        return null;
    }

    @Override
    public User findUserByEmail(String email) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getEmail().equals(email)) {
                return users.get(i);
            }
        }

        return null;
    }
}
