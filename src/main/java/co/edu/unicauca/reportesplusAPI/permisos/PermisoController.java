package co.edu.unicauca.reportesplusAPI.permisos;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/permisos")
@RequiredArgsConstructor
public class PermisoController {

    private final PermisoService permisoService;

    @PostMapping
    public ResponseEntity<NewPermisoResponseDTO> crearPermiso(
            @Valid @RequestBody PermisoRequestDTO requestDTO) {
        log.info("POST /api/v1/permisos - Crear permiso");

        NewPermisoResponseDTO response = permisoService.crearPermiso(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PermisoResponseDTO>> obtenerPermisosDelUsuario(Authentication authentication) {
        log.info("GET /api/v1/permisos - Obtener permisos del usuario autenticado");

        Jwt jwt = (Jwt) authentication.getPrincipal();

        var email =  jwt.getClaim("email");
        List<PermisoResponseDTO> response = permisoService.obtenerPermisosPorUsuario(email.toString());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PermisoResponseDTO>> obtenerTodosLosPermisos(Authentication authentication) {
        log.info("GET /api/v1/permisos/all - Obtener permisos de todos los usuarios");

        List<PermisoResponseDTO> response = permisoService.obtenerPermisos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/usuario/{correo}")
    public ResponseEntity<List<PermisoResponseDTO>> obtenerPermisosPorUsuario(
            @PathVariable String correo) {
        log.info("GET /api/v1/permisos/usuario/{} - Obtener permisos por usuario", correo);

        List<PermisoResponseDTO> response = permisoService.obtenerPermisosPorUsuario(correo);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/destino/{idDestino}")
    public ResponseEntity<List<PermisoResponseDTO>> obtenerPermisosPorDestino(
            @PathVariable String idDestino) {
        log.info("GET /api/v1/permisos/destino/{} - Obtener permisos por destino", idDestino);

        List<PermisoResponseDTO> response = permisoService.obtenerPermisosPorDestino(idDestino);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/verificar")
    public ResponseEntity<Map<String, Boolean>> verificarPermiso(
            @RequestParam String idUsuario,
            @RequestParam String idDestino) {
        log.info("GET /api/v1/permisos/verificar - Usuario={}, Destino={}", idUsuario, idDestino);

        boolean tienePermiso = permisoService.tienePermiso(idUsuario, idDestino);

        Map<String, Boolean> response = new HashMap<>();
        response.put("tienePermiso", tienePermiso);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PermisoResponseDTO> actualizarPermiso(
            @PathVariable Long id,
            @Valid @RequestBody PermisoRequestDTO requestDTO) {
        log.info("PUT /api/v1/permisos/{} - Actualizar permiso", id);

        PermisoResponseDTO response = permisoService.actualizarPermiso(id, requestDTO);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPermiso(@PathVariable Long id) {
        log.info("DELETE /api/v1/permisos/{} - Eliminar permiso", id);

        permisoService.eliminarPermiso(id);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/usuario/{idUsuario}")
    public ResponseEntity<Void> eliminarPermisosPorUsuario(@PathVariable String idUsuario) {
        log.info("DELETE /api/v1/permisos/usuario/{} - Eliminar permisos por usuario", idUsuario);

        permisoService.eliminarPermisosPorUsuario(idUsuario);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/destino/{idDestino}")
    public ResponseEntity<Void> eliminarPermisosPorDestino(@PathVariable String idDestino) {
        log.info("DELETE /api/v1/permisos/destino/{} - Eliminar permisos por destino", idDestino);

        permisoService.eliminarPermisosPorDestino(idDestino);

        return ResponseEntity.noContent().build();
    }

}