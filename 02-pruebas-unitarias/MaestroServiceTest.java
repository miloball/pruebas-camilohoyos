package com.linguify.linguify_backend;

import com.linguify.linguify_backend.model.Usuario;
import com.linguify.linguify_backend.repository.UsuarioRepository;
import com.linguify.linguify_backend.service.UsuarioService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaestroServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario1;
    private Usuario usuario2;

    @BeforeEach
    void setUp() {
        usuario1 = new Usuario();
        usuario1.setId(1L);
        usuario1.setNombre("Juan Perez");
        usuario1.setCorreo("juan@linguify.com");
        usuario1.setPassword("Juan1234");
        usuario1.setRol("Estudiante");
        usuario1.setActivo(true);

        usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setNombre("Maria Lopez");
        usuario2.setCorreo("maria@linguify.com");
        usuario2.setPassword("Maria1234");
        usuario2.setRol("Profesor");
        usuario2.setActivo(true);
    }

    @Test
    @DisplayName("Listar todos los usuarios retorna lista no vacia")
    void testListarTodos() {
        when(usuarioRepository.findAll()).thenReturn(Arrays.asList(usuario1, usuario2));

        List<Usuario> lista = usuarioService.listarTodos();

        assertNotNull(lista);
        assertEquals(2, lista.size());
    }

    @Test
    @DisplayName("Crear usuario valido lo guarda correctamente")
    void testCrearUsuarioValido() {
        when(usuarioRepository.existsByCorreo("juan@linguify.com")).thenReturn(false);
        when(usuarioRepository.save(usuario1)).thenReturn(usuario1);

        Usuario creado = usuarioService.crear(usuario1);

        assertNotNull(creado);
        assertEquals("Juan Perez", creado.getNombre());
        verify(usuarioRepository, times(1)).save(usuario1);
    }

    @Test
    @DisplayName("Crear usuario con correo duplicado lanza excepcion")
    void testCrearUsuarioCorreoDuplicado() {
        when(usuarioRepository.existsByCorreo("juan@linguify.com")).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(usuario1));

        assertEquals("El correo ya está registrado", ex.getMessage());
    }

    @Test
    @DisplayName("Crear usuario sin nombre lanza excepcion")
    void testCrearUsuarioSinNombre() {
        usuario1.setNombre("");
        when(usuarioRepository.existsByCorreo("juan@linguify.com")).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(usuario1));

        assertEquals("El nombre es obligatorio", ex.getMessage());
    }

    @Test
    @DisplayName("Editar usuario existente actualiza los datos")
    void testEditarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario1));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario1);

        Usuario datos = new Usuario();
        datos.setNombre("Juan Actualizado");
        datos.setRol("Profesor");
        datos.setActivo(true);

        Usuario editado = usuarioService.editar(1L, datos);

        assertNotNull(editado);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Eliminar usuario existente lo borra correctamente")
    void testEliminarUsuario() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);
        doNothing().when(usuarioRepository).deleteById(1L);

        assertDoesNotThrow(() -> usuarioService.eliminar(1L));
        verify(usuarioRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Eliminar usuario inexistente lanza excepcion")
    void testEliminarUsuarioInexistente() {
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.eliminar(99L));

        assertEquals("Usuario no encontrado", ex.getMessage());
    }
}