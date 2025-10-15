package co.edu.unicauca.reportesplusAPI.usuario;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class UsuarioDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<UsuarioModel> usuarioRowMapper = (rs, rowNum) ->
            UsuarioModel.builder()
                    .idUsuario(rs.getLong("ID_USUARIO"))
                    .nombre(rs.getString("NOMBRE"))
                    .correo(rs.getString("CORREO"))
                    .idRol(rs.getLong("ID_ROL"))
                    .build();

    public UsuarioModel save(UsuarioModel usuario) {
        log.info("Guardando usuario: {}", usuario.getCorreo());

        String sql = "INSERT INTO REPORTESPLUS.USUARIO (ID_USUARIO, NOMBRE, CORREO, ID_ROL) " +
                "VALUES (SEQ_USUARIO.NEXTVAL, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ID_USUARIO"});
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setLong(3, usuario.getIdRol());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            usuario.setIdUsuario(key.longValue());
        }

        log.info("Usuario guardado con ID: {}", usuario.getIdUsuario());
        return usuario;
    }

    public Optional<UsuarioModel> findById(Long id) {
        log.info("Buscando usuario con ID: {}", id);

        String sql = "SELECT ID_USUARIO, NOMBRE, CORREO, ID_ROL " +
                "FROM REPORTESPLUS.USUARIO WHERE ID_USUARIO = ?";

        try {
            UsuarioModel usuario = jdbcTemplate.queryForObject(sql, usuarioRowMapper, id);
            return Optional.ofNullable(usuario);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Usuario no encontrado con ID: {}", id);
            return Optional.empty();
        }
    }

    public List<UsuarioModel> findAll() {
        log.info("Consultando todos los usuarios");

        String sql = "SELECT ID_USUARIO, NOMBRE, CORREO, ID_ROL FROM REPORTESPLUS.USUARIO " +
                "ORDER BY ID_USUARIO DESC";

        return jdbcTemplate.query(sql, usuarioRowMapper);
    }

    public Optional<UsuarioModel> findByCorreo(String correo) {
        log.info("Buscando usuario por correo: {}", correo);

        String sql = "SELECT ID_USUARIO, NOMBRE, CORREO, ID_ROL " +
                "FROM REPORTESPLUS.USUARIO WHERE CORREO = ?";

        try {
            UsuarioModel usuario = jdbcTemplate.queryForObject(sql, usuarioRowMapper, correo);
            return Optional.ofNullable(usuario);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Usuario no encontrado con correo: {}", correo);
            return Optional.empty();
        }
    }

    public UsuarioModel update(UsuarioModel usuario) {
        log.info("Actualizando usuario con ID: {}", usuario.getIdUsuario());

        String sql = "UPDATE REPORTESPLUS.USUARIO SET NOMBRE = ?, CORREO = ?, ID_ROL = ? " +
                "WHERE ID_USUARIO = ?";

        int rows = jdbcTemplate.update(sql,
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getIdRol(),
                usuario.getIdUsuario()
        );

        if (rows == 0) {
            throw new RuntimeException("Usuario no encontrado con ID: " + usuario.getIdUsuario());
        }

        log.info("Usuario actualizado exitosamente");
        return usuario;
    }

    public void deleteById(Long id) {
        log.info("Eliminando usuario con ID: {}", id);

        String sql = "DELETE FROM REPORTESPLUS.USUARIO WHERE ID_USUARIO = ?";

        int rows = jdbcTemplate.update(sql, id);

        if (rows == 0) {
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }

        log.info("Usuario eliminado exitosamente");
    }

    public boolean existsByCorreo(String correo) {
        String sql = "SELECT COUNT(*) FROM REPORTESPLUS.USUARIO WHERE CORREO = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, correo);
        return count != null && count > 0;
    }
}