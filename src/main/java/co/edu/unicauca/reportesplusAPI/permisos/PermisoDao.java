package co.edu.unicauca.reportesplusAPI.permisos;

import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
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
public class PermisoDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<PermisoModel> permisoRowMapper = (rs, rowNum) ->
            PermisoModel.builder()
                    .id(rs.getLong("ID"))
                    .idUsuario(rs.getString("ID_USUARIO"))
                    .idDestino(rs.getString("ID_DESTINO"))
                    .destino(rs.getString("DESTINO"))
                    .correo(rs.getString("CORREO"))
                    .rol(rs.getString("ROL"))
                    .build();

    public PermisoModel save(PermisoModel permiso) {
        log.info("Guardando permiso: Usuario={}, Destino={}",
                permiso.getIdUsuario(), permiso.getIdDestino());

        String sql = "INSERT INTO REPORTESPLUS.PERMISOS (ID_USUARIO, ID_DESTINO) " +
                "VALUES (?, ?)";

        jdbcTemplate.update(sql, permiso.getIdUsuario(), permiso.getIdDestino());

        // Recuperar el correo generado
        String sqlSelect = "SELECT CORREO FROM REPORTESPLUS.USUARIO " +
                "WHERE ID_USUARIO = ?";

        String correo = jdbcTemplate.queryForObject(sqlSelect, String.class,
                permiso.getIdUsuario());

        permiso.setCorreo(correo);
        log.info("Permiso guardado con ID: {}", permiso.getId());
        return permiso;
    }

    public Optional<List<PermisoModel>> findAll() {
        log.info("Consultando todos los permisos");

        String sql = "SELECT PE.ID, PE.ID_USUARIO, PE.ID_DESTINO, DE.DESTDESC AS DESTINO, US.CORREO, RO.DESCRIPCION AS ROL " +
                "FROM REPORTESPLUS.PERMISOS PE " +
                "INNER JOIN REPORTESPLUS.USUARIO US ON US.ID_USUARIO = PE.ID_USUARIO " +
                "INNER JOIN REPORTESPLUS.ROL RO ON RO.ID_ROL = US.ID_ROL " +
                "INNER JOIN FPL.DESTINO DE ON DE.DESTCODI = PE.ID_DESTINO ";
        try {
            List<PermisoModel> permisos = jdbcTemplate.query(sql, permisoRowMapper);

            if (permisos.isEmpty()) {
                log.warn("No se encontraron permisos");
                return Optional.empty();
            }

            return Optional.of(permisos);

        } catch (DataAccessException e) {
            log.error("Error al consultar los permisos de los usuarios", e);
            return Optional.empty();
        }

    }

    public Optional<PermisoModel> findById(Long id) {
        log.info("Buscando permiso con ID: {}", id);

        String sql = "SELECT ID, ID_USUARIO, ID_DESTINO " +
                "FROM REPORTESPLUS.PERMISOS WHERE ID = ?";

        try {
            PermisoModel permiso = jdbcTemplate.queryForObject(sql, permisoRowMapper, id);
            return Optional.ofNullable(permiso);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Permiso no encontrado con ID: {}", id);
            return Optional.empty();
        }
    }

    public List<PermisoModel> findByUsuario(String correo) {
        log.info("Buscando permisos del usuario: {}", correo);

        String sql = "SELECT PE.ID, PE.ID_USUARIO, PE.ID_DESTINO, DE.DESTDESC AS DESTINO, US.CORREO, RO.DESCRIPCION AS ROL " +
        "FROM REPORTESPLUS.PERMISOS PE " +
        "INNER JOIN REPORTESPLUS.USUARIO US ON US.ID_USUARIO = PE.ID_USUARIO " +
        "INNER JOIN REPORTESPLUS.ROL RO ON RO.ID_ROL = US.ID_ROL " +
        "INNER JOIN FPL.DESTINO DE ON DE.DESTCODI = PE.ID_DESTINO " +
        "WHERE US.CORREO = ? ORDER BY PE.ID DESC ";

        return jdbcTemplate.query(sql, permisoRowMapper, correo);
    }

    public List<PermisoModel> findByDestino(String idDestino) {
        log.info("Buscando permisos para el destino: {}", idDestino);

        String sql = "SELECT ID, ID_USUARIO, ID_DESTINO " +
                "FROM REPORTESPLUS.PERMISOS WHERE ID_DESTINO = ? " +
                "ORDER BY ID";

        return jdbcTemplate.query(sql, permisoRowMapper, idDestino);
    }

    public Optional<PermisoModel> findByUsuarioAndDestino(String idUsuario, String idDestino) {
        log.info("Buscando permiso: Usuario={}, Destino={}", idUsuario, idDestino);

        String sql = "SELECT ID, ID_USUARIO, ID_DESTINO " +
                "FROM REPORTESPLUS.PERMISOS " +
                "WHERE ID_USUARIO = ? AND ID_DESTINO = ?";

        try {
            PermisoModel permiso = jdbcTemplate.queryForObject(sql, permisoRowMapper, idUsuario, idDestino);
            return Optional.ofNullable(permiso);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Permiso no encontrado: Usuario={}, Destino={}", idUsuario, idDestino);
            return Optional.empty();
        }
    }

    public PermisoModel update(PermisoModel permiso) {
        log.info("Actualizando permiso con ID: {}", permiso.getId());

        String sql = "UPDATE REPORTESPLUS.PERMISOS " +
                "SET ID_USUARIO = ?, ID_DESTINO = ? " +
                "WHERE ID = ?";

        int rows = jdbcTemplate.update(sql,
                permiso.getIdUsuario(),
                permiso.getIdDestino(),
                permiso.getId()
        );

        if (rows == 0) {
            throw new RuntimeException("Permiso no encontrado con ID: " + permiso.getId());
        }

        log.info("Permiso actualizado exitosamente");
        return permiso;
    }

    public void deleteById(Long id) {
        log.info("Eliminando permiso con ID: {}", id);

        String sql = "DELETE FROM REPORTESPLUS.PERMISOS WHERE ID = ?";

        int rows = jdbcTemplate.update(sql, id);

        if (rows == 0) {
            throw new RuntimeException("Permiso no encontrado con ID: " + id);
        }

        log.info("Permiso eliminado exitosamente");
    }

    public void deleteByUsuario(String idUsuario) {
        log.info("Eliminando todos los permisos del usuario: {}", idUsuario);

        String sql = "DELETE FROM REPORTESPLUS.PERMISOS WHERE ID_USUARIO = ?";

        int rows = jdbcTemplate.update(sql, idUsuario);

        log.info("Se eliminaron {} permisos del usuario: {}", rows, idUsuario);
    }

    public void deleteByDestino(String idDestino) {
        log.info("Eliminando todos los permisos del destino: {}", idDestino);

        String sql = "DELETE FROM REPORTESPLUS.PERMISOS WHERE ID_DESTINO = ?";

        int rows = jdbcTemplate.update(sql, idDestino);

        log.info("Se eliminaron {} permisos del destino: {}", rows, idDestino);
    }

    public boolean existsByUsuarioAndDestino(String idUsuario, String idDestino) {
        String sql = "SELECT COUNT(*) FROM REPORTESPLUS.PERMISOS " +
                "WHERE ID_USUARIO = ? AND ID_DESTINO = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, idUsuario, idDestino);
        return count != null && count > 0;
    }

    public Long countByUsuario(String idUsuario) {
        String sql = "SELECT COUNT(*) FROM REPORTESPLUS.PERMISOS WHERE ID_USUARIO = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, idUsuario);
    }

    public Long countByDestino(String idDestino) {
        String sql = "SELECT COUNT(*) FROM REPORTESPLUS.PERMISOS WHERE ID_DESTINO = ?";
        return jdbcTemplate.queryForObject(sql, Long.class, idDestino);
    }
}