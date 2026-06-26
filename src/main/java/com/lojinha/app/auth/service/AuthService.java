package com.lojinha.app.auth.service;

import com.lojinha.app.auth.dto.LoginRequest;
import com.lojinha.app.auth.dto.LoginResponse;
import com.lojinha.app.auth.dto.RegisterRequest;
import com.lojinha.app.auth.model.Role;
import com.lojinha.app.auth.model.User;
import com.lojinha.app.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        var user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        boolean senhaCorreta = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!senhaCorreta) {
            throw new RuntimeException("Senha inválida");
        }

        String token = jwtService.gerarToken(
                user.getEmail(),
                user.getRole()
        );
        return new LoginResponse(token);
    }

    public void register(RegisterRequest request) {

        var userExists = userRepository.findByEmail(request.email());

        if (userExists.isPresent()) {
            throw new RuntimeException("Usuário já existe");
        }

        String encryptedPassword = passwordEncoder.encode(request.password());

        User user = new User(
                request.email(),
                encryptedPassword,
                Role.ROLE_USER
        );

        userRepository.save(user);
    }
}