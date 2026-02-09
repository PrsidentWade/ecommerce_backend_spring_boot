package org.president.ecommerce.Controller;

import lombok.RequiredArgsConstructor;
import org.president.ecommerce.DTO.Request.AuthRequest;
import org.president.ecommerce.DTO.Request.RegisterRequest;
import org.president.ecommerce.DTO.Response.AuthResponse;
import org.president.ecommerce.DTO.Response.UserDto;
import org.president.ecommerce.Service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public UserDto register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

}
