package org.president.ecommerce.Service;

import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.Token;
import org.president.ecommerce.DTO.Request.AuthRequest;
import org.president.ecommerce.DTO.Request.RegisterRequest;
import org.president.ecommerce.DTO.Response.AuthResponse;
import org.president.ecommerce.DTO.Response.UserDto;
import org.president.ecommerce.Entity.Role;
import org.president.ecommerce.Entity.User;
import org.president.ecommerce.Mapper.UserMapper;
import org.president.ecommerce.Repository.UserRepository;
import org.president.ecommerce.Security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements AuthImpl{
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    @Override
    public UserDto register(RegisterRequest request) {
        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists");
        }

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already used");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid username or password");
        }
        String token = jwtUtil.geneateToken(user);

        return new AuthResponse(token);
    }

    @Override
    public void logout(Token token) {
        // se deconnecter en supprimant le token du client ou en le rendant invalide

    }
}
