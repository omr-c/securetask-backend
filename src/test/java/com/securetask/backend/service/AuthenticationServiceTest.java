package com.securetask.backend.service;

import com.securetask.backend.dto.AuthenticationResponse;
import com.securetask.backend.dto.RegisterRequest;
import com.securetask.backend.model.User;
import com.securetask.backend.repository.UserRepository;
import com.securetask.backend.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthenticationServiceTest {

    @InjectMocks
    private AuthenticationService authenticationService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @Mock
    private AuthenticationManager authenticationManager;

    @BeforeEach
    void setUp() {
        // Inicializa los mocks antes de cada test
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void register_ShouldSaveUserAndReturnToken() {
        // 1. Arrange (Preparar los datos)
        RegisterRequest request = RegisterRequest.builder()
                .firstName("Omar")
                .lastName("Dev")
                .email("omar@test.com")
                .password("password123")
                .build();

        User savedUser = User.builder()
                .email("omar@test.com")
                .build();

        // Configuramos los mocks para que respondan lo que queremos
        when(passwordEncoder.encode(anyString())).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(jwtService.generateToken(any(User.class))).thenReturn("mocked-jwt-token");

        // 2. Act (Ejecutar la accion)
        AuthenticationResponse response = authenticationService.register(request);

        // 3. Assert (Verificar resultados)
        assertNotNull(response);
        assertEquals("mocked-jwt-token", response.getToken());

        // Verificamos que se llamo al repositorio para guardar
        verify(userRepository, times(1)).save(any(User.class));
        // Verificamos que la contraseña se intento encriptar
        verify(passwordEncoder, times(1)).encode("password123");
    }
}