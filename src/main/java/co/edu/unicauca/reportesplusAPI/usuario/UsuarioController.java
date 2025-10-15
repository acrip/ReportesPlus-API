package co.edu.unicauca.reportesplusAPI.usuario;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(
            @Valid @RequestBody UsuarioRequestDTO requestDTO) {
        log.info("POST /api/v1/usuarios - Crear usuario: {}", requestDTO.getCorreo());

        UsuarioResponseDTO response = usuarioService.crearUsuario(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorId(@PathVariable Long id) {
        log.info("GET /api/v1/usuarios/{} - Obtener usuario por ID", id);

        UsuarioResponseDTO response = usuarioService.obtenerUsuarioPorId(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> obtenerTodosLosUsuarios() {
        log.info("GET /api/v1/usuarios - Obtener todos los usuarios");

        List<UsuarioResponseDTO> response = usuarioService.obtenerTodosLosUsuarios();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/correo/{correo}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorCorreo(@PathVariable String correo) {
        log.info("GET /api/v1/usuarios/correo/{} - Obtener usuario por correo", correo);

        UsuarioResponseDTO response = usuarioService.obtenerUsuarioPorCorreo(correo);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequestDTO requestDTO) {
        log.info("PUT /api/v1/usuarios/{} - Actualizar usuario", id);

        UsuarioResponseDTO response = usuarioService.actualizarUsuario(id, requestDTO);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        log.info("DELETE /api/v1/usuarios/{} - Eliminar usuario", id);

        usuarioService.eliminarUsuario(id);

        return ResponseEntity.noContent().build();
    }
}