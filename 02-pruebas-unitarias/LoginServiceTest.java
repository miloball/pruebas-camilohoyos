package com.linguify.linguify_backend;

import com.linguify.linguify_backend.model.Usuario;
import com.linguify.linguify_backend.repository.UsuarioRepository;
import com.linguify.linguify_backend.service.UsuarioService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuarioActivo;
    private Usuario usuarioInactivo;

    @BeforeEach
    void setUp() {
        usuarioActivo = new Usuario();
        usuarioActivo.setId(1L);
        usuarioActivo.setNombre("Admin");
        usuarioActivo.setCorreo("admin@linguify.com");
        usuarioActivo.setPassword("Admin1234");
        usuarioActivo.setRol("Administrador");
        usuarioActivo.setActivo(true);

        usuarioInactivo = new Usuario();
        usuarioInactivo.setId(3L);
        usuarioInactivo.setNombre("Inactivo");
        usuarioInactivo.setCorreo("inactivo@linguify.com");
        usuarioInactivo.setPassword("Inact1234");
        usuarioInactivo.setRol("Estudiante");
        usuarioInactivo.setActivo(false);
    }

    @Test
    @DisplayName("Login exitoso con credenciales validas")
    void testLoginExitoso() {
        when(usuarioRepository.findByCorreo("admin@linguify.com"))
                .thenReturn(Optional.of(usuarioActivo));

        boolean resultado = usuarioService.autenticar("admin@linguify.com", "Admin1234");

        assertTrue(resultado, "El login debe ser exitoso con credenciales validas");
    }

    @Test
    @DisplayName("Login fallido con password incorrecta")
    void testLoginPasswordIncorrecto() {
        when(usuarioRepository.findByCorreo("admin@linguify.com"))
                .thenReturn(Optional.of(usuarioActivo));

        boolean resultado = usuarioService.autenticar("admin@linguify.com", "wrongpassword");

        assertFalse(resultado, "El login debe fallar con password incorrecta");
    }

    @Test
    @DisplayName("Login fallido con usuario inexistente")
    void testLoginUsuarioInexistente() {
        when(usuarioRepository.findByCorreo("noexiste@linguify.com"))
                .thenReturn(Optional.empty());

        boolean resultado = usuarioService.autenticar("noexiste@linguify.com", "cualquier");

        assertFalse(resultado, "El login debe fallar con usuario inexistente");
    }

    @Test
    @DisplayName("Login rechazado para usuario inactivo")
    void testLoginUsuarioInactivo() {
        when(usuarioRepository.findByCorreo("inactivo@linguify.com"))
                .thenReturn(Optional.of(usuarioInactivo));

        boolean resultado = usuarioService.autenticar("inactivo@linguify.com", "Inact1234");

        assertFalse(resultado, "El login debe rechazar usuarios inactivos");
    }

    @Test
    @DisplayName("Usuario activo es reconocido correctamente")
    void testUsuarioEstaActivo() {
        when(usuarioRepository.findByCorreo("admin@linguify.com"))
                .thenReturn(Optional.of(usuarioActivo));

        boolean activo = usuarioService.estaActivo("admin@linguify.com");

        assertTrue(activo, "El usuario activo debe ser reconocido");
    }

    @Test
    @DisplayName("Usuario inactivo es reconocido correctamente")
    void testUsuarioEstaInactivo() {
        when(usuarioRepository.findByCorreo("inactivo@linguify.com"))
                .thenReturn(Optional.of(usuarioInactivo));

        boolean activo = usuarioService.estaActivo("inactivo@linguify.com");

        assertFalse(activo, "El usuario inactivo debe ser reconocido");
    }
}