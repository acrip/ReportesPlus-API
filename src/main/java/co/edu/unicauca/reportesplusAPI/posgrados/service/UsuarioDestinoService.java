package co.edu.unicauca.reportesplusAPI.posgrados.service;

import co.edu.unicauca.reportesplusAPI.posgrados.dao.UsuarioDestinoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.entity.UsuarioDestinoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.mapper.UsuarioDestinoMapper;
import co.edu.unicauca.reportesplusAPI.posgrados.response.AccesosUsuarioResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.response.UsuarioDestinoResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioDestinoService {

    private final UsuarioDestinoDao usuarioDestinoDao;
    private final UsuarioDestinoMapper usuarioDestinoMapper;

    public UsuarioDestinoService(UsuarioDestinoDao usuarioDestinoDao, UsuarioDestinoMapper usuarioDestinoMapper) {
        this.usuarioDestinoDao = usuarioDestinoDao;
        this.usuarioDestinoMapper = usuarioDestinoMapper;
    }

    public List<UsuarioDestinoResponseDto> obtenerTodos() {
        return usuarioDestinoMapper.toDtoList(usuarioDestinoDao.encontrarTodos());
    }

    public AccesosUsuarioResponseDto obtenerPorUsuario(String usuario) {
        List<UsuarioDestinoEntity> entidades = usuarioDestinoDao.encontrarPorUsuario(usuario);
        List<String> idDestinos = entidades.stream()
                .map(UsuarioDestinoEntity::getIdDestino)
                .toList();

        return AccesosUsuarioResponseDto.builder()
                .usuario(usuario)
                .idDestinos(idDestinos)
                .build();
    }

    public List<UsuarioDestinoResponseDto> obtenerPorDestino(String idDestino) {
        return usuarioDestinoMapper.toDtoList(usuarioDestinoDao.encontrarPorIdDestino(idDestino));
    }

    public UsuarioDestinoResponseDto crear(UsuarioDestinoResponseDto dto) {
        UsuarioDestinoEntity entity = new UsuarioDestinoEntity(null, dto.getUsuario(), dto.getIdDestino());
        usuarioDestinoDao.guardar(entity);
        // ⚠️ Si quieres devolver el ID generado por la secuencia de Oracle,
        // deberías usar dao.guardarYRetornarId(entity) y setear el ID en entity.
        return usuarioDestinoMapper.toDto(entity);
    }

    public void eliminar(Long id) {
        usuarioDestinoDao.eliminarPorId(id);
    }
}
