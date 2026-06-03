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
class TransaccionalServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Test User");
        usuario.setCorreo("test@linguify.com");
        usuario.setPassword("Test1234");
        usuario.setRol("Estudiante");
        usuario.setActivo(true);
    }

    @Test
    @DisplayName("Cambiar estado a inactivo deshabilita el usuario")
    void testDeshabilitarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.cambiarEstado(1L, false);

        assertNotNull(resultado);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Cambiar estado a activo habilita el usuario")
    void testHabilitarUsuario() {
        usuario.setActivo(false);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.cambiarEstado(1L, true);

        assertNotNull(resultado);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Cambiar estado de usuario inexistente lanza excepcion")
    void testCambiarEstadoUsuarioInexistente() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.cambiarEstado(99L, false));

        assertEquals("Usuario no encontrado", ex.getMessage());
    }

    @Test
    @DisplayName("Editar usuario inexistente lanza excepcion")
    void testEditarUsuarioInexistente() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Usuario datos = new Usuario();
        datos.setNombre("Nuevo nombre");
        datos.setRol("Estudiante");
        datos.setActivo(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.editar(99L, datos));

        assertEquals("Usuario no encontrado", ex.getMessage());
    }

    @Test
    @DisplayName("Usuario inexistente retorna inactivo en estaActivo")
    void testUsuarioInexistenteRetornaInactivo() {
        when(usuarioRepository.findByCorreo("noexiste@linguify.com"))
                .thenReturn(Optional.empty());

        boolean activo = usuarioService.estaActivo("noexiste@linguify.com");

        assertFalse(activo);
    }
}