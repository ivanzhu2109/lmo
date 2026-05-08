package com.longmao.league.web.api;

import com.longmao.league.application.UserService;
import com.longmao.league.domain.Role;
import com.longmao.league.domain.UserAccount;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserAccount register(@RequestBody RegisterRequest request) {
        return userService.register(request.username(), request.password(), request.roles());
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return new LoginResponse(userService.authenticate(request.username(), request.password()));
    }

    public record RegisterRequest(String username, String password, Set<Role> roles) {
    }

    public record LoginRequest(String username, String password) {
    }

    public record LoginResponse(boolean authenticated) {
    }
}
