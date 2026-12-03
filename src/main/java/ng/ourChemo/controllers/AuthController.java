package ng.ourChemo.controllers;

import ng.ourChemo.dto.LoginRequest;
import ng.ourChemo.dto.LoginResponse;
import ng.ourChemo.exception.AuthenticationException;
import ng.ourChemo.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            return new ResponseEntity<Object>(response, HttpStatus.OK);
        } catch (AuthenticationException exception) {
            return new ResponseEntity<Object>(exception.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }
}
