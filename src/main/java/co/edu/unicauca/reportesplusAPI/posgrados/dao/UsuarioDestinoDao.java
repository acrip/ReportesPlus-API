package co.edu.unicauca.reportesplusAPI.posgrados.dao;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.UsuarioDestinoEntity;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class UsuarioDestinoDao {

    private final JdbcTemplate jdbcTemplate;

    public UsuarioDestinoDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Buscar por PK (ID)
     */
    public Optional<UsuarioDestinoEntity> encontrarPorId(Long id) {
        String sql = "SELECT ID, USUARIO, IDDESTINO FROM USUARIODESTINO WHERE ID = ?";
        try {
            UsuarioDestinoEntity ud = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> new UsuarioDestinoEntity(
                            rs.getLong("ID"),
                            rs.getString("USUARIO"),
                            rs.getString("IDDESTINO")
                    ),
                    id
            );
            return Optional.ofNullable(ud);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    /**
     * Listar todos
     */
    public List<UsuarioDestinoEntity> encontrarTodos() {
        String sql = "SELECT ID, USUARIO, IDDESTINO FROM REPORTESPLUS.USUARIODESTINO";
        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new UsuarioDestinoEntity(
                        rs.getLong("ID"),
                        rs.getString("USUARIO"),
                        rs.getString("IDDESTINO")
                )
        );
    }

    /**
     * Buscar por nombre de usuario
     */
    public List<UsuarioDestinoEntity> encontrarPorUsuario(String usuario) {
        String sql = "SELECT ID, USUARIO, IDDESTINO FROM REPORTESPLUS.USUARIODESTINO WHERE USUARIO = ?";
        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new UsuarioDestinoEntity(
                        rs.getLong("ID"),
                        rs.getString("USUARIO"),
                        rs.getString("IDDESTINO")
                ),
                usuario
        );
    }

    /**
     * Buscar por idDestino (posgrado)
     */
    public List<UsuarioDestinoEntity> encontrarPorIdDestino(String idDestino) {
        String sql = "SELECT ID, USUARIO, IDDESTINO FROM USUARIODESTINO WHERE IDDESTINO = ?";
        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new UsuarioDestinoEntity(
                        rs.getLong("ID"),
                        rs.getString("USUARIO"),
                        rs.getString("IDDESTINO")
                ),
                idDestino
        );
    }

    /**
     * Guardar (insert). Devuelve filas afectadas.
     * Nota: aquí se asume que existe una secuencia en Oracle llamada USUARIODESTINO_SEQ;
     * si tu secuencia tiene otro nombre, cámbiala en la consulta.
     */
    public int guardar(UsuarioDestinoEntity entity) {
        String sql = "INSERT INTO USUARIODESTINO (ID, USUARIO, IDDESTINO) " +
                "VALUES (USUARIODESTINO_SEQ.NEXTVAL, ?, ?)";
        return jdbcTemplate.update(sql, entity.getUsuario(), entity.getIdDestino());
    }

    /**
     * Guardar y retornar el ID generado (opcional).
     * -> Intenta usar GeneratedKeyHolder. En Oracle puede requerir configuración/driver que soporte RETURNING.
     * -> Si tu entorno no soporta, usa SimpleJdbcInsert o consulta la secuencia manualmente antes del insert.
     */
    public Optional<Long> guardarYRetornarId(UsuarioDestinoEntity entity) {
        String sql = "INSERT INTO USUARIODESTINO (ID, USUARIO, IDDESTINO) " +
                "VALUES (USUARIODESTINO_SEQ.NEXTVAL, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] {"ID"});
            ps.setString(1, entity.getUsuario());
            ps.setString(2, entity.getIdDestino());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        return key != null ? Optional.of(key.longValue()) : Optional.empty();
    }

    /**
     * Eliminar por id
     */
    public int eliminarPorId(Long id) {
        String sql = "DELETE FROM USUARIODESTINO WHERE ID = ?";
        return jdbcTemplate.update(sql, id);
    }
}