package co.edu.unicauca.reportesplusAPI.usuario;

import co.edu.unicauca.reportesplusAPI.exception.DuplicateResourceException;
import co.edu.unicauca.reportesplusAPI.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioDao usuarioDao;

    @Transactional
    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO requestDTO) {
        log.info("Creando nuevo usuario: {}", requestDTO.getCorreo());

        // Validar que el correo no exista
        if (usuarioDao.existsByCorreo(requestDTO.getCorreo())) {
            throw new DuplicateResourceException(
                    "Ya existe un usuario con el correo: " + requestDTO.getCorreo()
            );
        }

        UsuarioModel usuario = UsuarioModel.builder()
                .nombre(requestDTO.getNombre())
                .correo(requestDTO.getCorreo())
                .idRol(requestDTO.getIdRol())
                .build();

        UsuarioModel usuarioGuardado = usuarioDao.save(usuario);

        return convertirADTO(usuarioGuardado);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO obtenerUsuarioPorId(Long id) {
        log.info("Obteniendo usuario por ID: {}", id);

        UsuarioModel usuario = usuarioDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con ID: " + id
                ));

        return convertirADTO(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> obtenerTodosLosUsuarios() {
        log.info("Obteniendo todos los usuarios");

        return usuarioDao.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO obtenerUsuarioPorCorreo(String correo) {
        log.info("Obteniendo usuario por correo: {}", correo);

        UsuarioModel usuario = usuarioDao.findByCorreo(correo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con correo: " + correo
                ));

        return convertirADTO(usuario);
    }

    @Transactional
    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioRequestDTO requestDTO) {
        log.info("Actualizando usuario con ID: {}", id);

        // Verificar que el usuario existe
        UsuarioModel usuarioExistente = usuarioDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con ID: " + id
                ));

        // Validar que el correo no esté en uso por otro usuario
        if (!usuarioExistente.getCorreo().equals(requestDTO.getCorreo())
                && usuarioDao.existsByCorreo(requestDTO.getCorreo())) {
            throw new DuplicateResourceException(
                    "El correo " + requestDTO.getCorreo() + " ya está en uso"
            );
        }

        usuarioExistente.setNombre(requestDTO.getNombre());
        usuarioExistente.setCorreo(requestDTO.getCorreo());
        usuarioExistente.setIdRol(requestDTO.getIdRol());

        UsuarioModel usuarioActualizado = usuarioDao.update(usuarioExistente);

        return convertirADTO(usuarioActualizado);
    }

    @Transactional
    public void eliminarUsuario(Long id) {
        log.info("Eliminando usuario con ID: {}", id);

        // Verificar que existe antes de eliminar
        if (usuarioDao.findById(id).isEmpty()) {
            throw new ResourceNotFoundException("Usuario no encontrado con ID: " + id);
        }

        usuarioDao.deleteById(id);
    }

    private UsuarioResponseDTO convertirADTO(UsuarioModel usuario) {
        return UsuarioResponseDTO.builder()
                .idUsuario(usuario.getIdUsuario())
                .nombre(usuario.getNombre())
                .correo(usuario.getCorreo())
                .idRol(usuario.getIdRol())
                .build();
    }
}