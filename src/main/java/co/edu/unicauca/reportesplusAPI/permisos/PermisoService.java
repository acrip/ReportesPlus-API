package co.edu.unicauca.reportesplusAPI.permisos;

import co.edu.unicauca.reportesplusAPI.destino.DestinoDao;
import co.edu.unicauca.reportesplusAPI.exception.DuplicateResourceException;
import co.edu.unicauca.reportesplusAPI.exception.ResourceNotFoundException;
import co.edu.unicauca.reportesplusAPI.usuario.UsuarioDao;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PermisoService {

    private final PermisoDao PermisoDao;
    private final UsuarioDao usuarioDao;
    private final DestinoDao destinoDao;

    @Transactional
    public PermisoResponseDTO crearPermiso(PermisoRequestDTO requestDTO) {
        log.info("Creando nuevo permiso: Usuario={}, Destino={}",
                requestDTO.getIdUsuario(), requestDTO.getIdDestino());

        // Validar que el usuario existe
        if (!usuarioDao.findById(Long.parseLong(requestDTO.getIdUsuario())).isPresent()) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + requestDTO.getIdUsuario()
            );
        }

        // Validar que el destino existe
        if (!destinoDao.existsByCodigo(requestDTO.getIdDestino())) {
            throw new ResourceNotFoundException(
                    "Destino no encontrado con código: " + requestDTO.getIdDestino()
            );
        }

        // Validar que no exista el permiso duplicado
        if (PermisoDao.existsByUsuarioAndDestino(
                requestDTO.getIdUsuario(), requestDTO.getIdDestino())) {
            throw new DuplicateResourceException(
                    "Ya existe un permiso para el usuario " + requestDTO.getIdUsuario() +
                            " y destino " + requestDTO.getIdDestino()
            );
        }

        PermisoModel permiso = PermisoModel.builder()
                .idUsuario(requestDTO.getIdUsuario())
                .idDestino(requestDTO.getIdDestino())
                .build();

        PermisoModel permisoGuardado = PermisoDao.save(permiso);

        return convertirADTO(permisoGuardado);
    }

    @Transactional(readOnly = true)
    public PermisoResponseDTO obtenerPermisoPorId(Long id) {
        log.info("Obteniendo permiso por ID: {}", id);

        PermisoModel permiso = PermisoDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Permiso no encontrado con ID: " + id
                ));

        return convertirADTO(permiso);
    }

    @Transactional(readOnly = true)
    public List<PermisoResponseDTO> obtenerTodosLosPermisos() {
        log.info("Obteniendo todos los permisos");

        return PermisoDao.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PermisoResponseDTO> obtenerPermisosPorUsuario(String correo) {
        log.info("Obteniendo permisos del usuario: {}", correo);

        // Validar que el usuario existe
        if (usuarioDao.findByCorreo(correo).isEmpty()) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + correo
            );
        }

        return PermisoDao.findByUsuario(correo).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PermisoResponseDTO> obtenerPermisosPorDestino(String idDestino) {
        log.info("Obteniendo permisos del destino: {}", idDestino);

        // Validar que el destino existe
        if (!destinoDao.existsByCodigo(idDestino)) {
            throw new ResourceNotFoundException(
                    "Destino no encontrado con código: " + idDestino
            );
        }

        return PermisoDao.findByDestino(idDestino).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean tienePermiso(String idUsuario, String idDestino) {
        log.info("Verificando permiso: Usuario={}, Destino={}", idUsuario, idDestino);
        return PermisoDao.existsByUsuarioAndDestino(idUsuario, idDestino);
    }

    @Transactional
    public PermisoResponseDTO actualizarPermiso(Long id, PermisoRequestDTO requestDTO) {
        log.info("Actualizando permiso con ID: {}", id);

        // Verificar que el permiso existe
        PermisoModel permisoExistente = PermisoDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Permiso no encontrado con ID: " + id
                ));

        // Validar que el usuario existe
        if (!usuarioDao.findById(Long.parseLong(requestDTO.getIdUsuario())).isPresent()) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + requestDTO.getIdUsuario()
            );
        }

        // Validar que el destino existe
        if (!destinoDao.existsByCodigo(requestDTO.getIdDestino())) {
            throw new ResourceNotFoundException(
                    "Destino no encontrado con código: " + requestDTO.getIdDestino()
            );
        }

        // Validar que no exista duplicado (excepto el actual)
        if ((!permisoExistente.getIdUsuario().equals(requestDTO.getIdUsuario()) ||
                !permisoExistente.getIdDestino().equals(requestDTO.getIdDestino())) &&
                PermisoDao.existsByUsuarioAndDestino(
                        requestDTO.getIdUsuario(), requestDTO.getIdDestino())) {
            throw new DuplicateResourceException(
                    "Ya existe un permiso para el usuario " + requestDTO.getIdUsuario() +
                            " y destino " + requestDTO.getIdDestino()
            );
        }

        permisoExistente.setIdUsuario(requestDTO.getIdUsuario());
        permisoExistente.setIdDestino(requestDTO.getIdDestino());

        PermisoModel permisoActualizado = PermisoDao.update(permisoExistente);

        return convertirADTO(permisoActualizado);
    }

    @Transactional
    public void eliminarPermiso(Long id) {
        log.info("Eliminando permiso con ID: {}", id);

        // Verificar que existe antes de eliminar
        if (!PermisoDao.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Permiso no encontrado con ID: " + id);
        }

        PermisoDao.deleteById(id);
    }

    @Transactional
    public void eliminarPermisosPorUsuario(String idUsuario) {
        log.info("Eliminando todos los permisos del usuario: {}", idUsuario);

        // Validar que el usuario existe
        if (!usuarioDao.findById(Long.parseLong(idUsuario)).isPresent()) {
            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + idUsuario
            );
        }

        PermisoDao.deleteByUsuario(idUsuario);
    }

    @Transactional
    public void eliminarPermisosPorDestino(String idDestino) {
        log.info("Eliminando todos los permisos del destino: {}", idDestino);

        // Validar que el destino existe
        if (!destinoDao.existsByCodigo(idDestino)) {
            throw new ResourceNotFoundException(
                    "Destino no encontrado con código: " + idDestino
            );
        }

        PermisoDao.deleteByDestino(idDestino);
    }

    @Transactional(readOnly = true)
    public Long contarPermisosPorUsuario(String idUsuario) {
        log.info("Contando permisos del usuario: {}", idUsuario);
        return PermisoDao.countByUsuario(idUsuario);
    }

    @Transactional(readOnly = true)
    public Long contarPermisosPorDestino(String idDestino) {
        log.info("Contando permisos del destino: {}", idDestino);
        return PermisoDao.countByDestino(idDestino);
    }

    private PermisoResponseDTO convertirADTO(PermisoModel permiso) {
        return PermisoResponseDTO.builder()
                .id(permiso.getId())
                .idUsuario(permiso.getIdUsuario())
                .idDestino(permiso.getIdDestino())
                .correo(permiso.getCorreo())
                .build();
    }
}