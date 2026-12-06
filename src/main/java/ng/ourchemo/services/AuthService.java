package ng.ourchemo.services;

import ng.ourchemo.data.models.User;
import ng.ourchemo.data.repositories.UserRepository;
import ng.ourchemo.dto.LoginRequest;
import ng.ourchemo.dto.LoginResponse;
import ng.ourchemo.exception.AuthenticationException;
import ng.ourchemo.exception.DatabaseException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {
        if (request == null || request.getUsername() == null || request.getPassword() == null) {
            throw new AuthenticationException("Invalid username or password.");
        }

        User user;
        try {
            user = userRepository.findByUsername(request.getUsername());
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the user account.");
        }

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AuthenticationException("Invalid username or password.");
        }

        LoginResponse response = new LoginResponse();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setFullName(user.getFullName());
        response.setMessage("Login successful.");
        return response;
    }
}
