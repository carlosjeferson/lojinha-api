package com.lojinha.app.auth.service;

import com.lojinha.app.auth.dto.LoginRequest;
import com.lojinha.app.auth.dto.LoginResponse;
import com.lojinha.app.auth.dto.RegisterRequest;
import com.lojinha.app.auth.model.Role;
import com.lojinha.app.auth.model.User;
import com.lojinha.app.auth.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.internal.verification.Times;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.mockito.ArgumentCaptor;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Captor
    private ArgumentCaptor<User> userCaptor;

    @Test
    void deveCadastrarUsuario() {

        RegisterRequest request = new RegisterRequest(
                "admin@loja.com",
                "123456"
        );

        when(userRepository.findByEmail(request.email()))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode(request.password()))
                .thenReturn("senha-criptografada");

        authService.register(request);

        verify(userRepository, times(1)).save(userCaptor.capture());

        User userSalvo = userCaptor.getValue();

        assertEquals(
                request.email(),
                userSalvo.getEmail()
        );

        assertEquals(
                "senha-criptografada",
                userSalvo.getPassword()
        );

        assertEquals(
                Role.ROLE_USER,
                userSalvo.getRole()
        );

    }

    @Test
    void deveRealizarLoginComSucesso() {

        LoginRequest request = new LoginRequest(
                "admin@loja.com",
                "123456"
        );

        User user = new User(
                "admin@loja.com",
                "senha-criptografada",
                Role.ROLE_USER
        );

        when(userRepository.findByEmail(request.email()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                request.password(),
                user.getPassword()))
                .thenReturn(true);

        when(jwtService.gerarToken(
                user.getEmail(),
                user.getRole()))
                .thenReturn("jwt-token-fake");

        LoginResponse response = authService.login(request);

        assertNotNull(response);

        assertEquals(
                "jwt-token-fake",
                response.token()
        );

        verify(userRepository).findByEmail(request.email());

        verify(passwordEncoder).matches(
                request.password(),
                user.getPassword()
        );

        verify(jwtService).gerarToken(
                user.getEmail(),
                user.getRole()
        );
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioJaExiste() {

        RegisterRequest request = new RegisterRequest(
                "admin@loja.com",
                "123456"
        );

        User user = new User(
                "admin@loja.com",
                "senha",
                Role.ROLE_USER
        );

        when(userRepository.findByEmail(request.email()))
                .thenReturn(Optional.of(user));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.register(request)
        );

        assertEquals(
                "Usuário já existe",
                exception.getMessage()
        );

        verify(userRepository).findByEmail(request.email());

        verify(userRepository, never()).save(any(User.class));
    }

}
