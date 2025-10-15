package co.edu.unicauca.reportesplusAPI.destino;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class DestinoDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<DestinoModel> destinoRowMapper = (rs, rowNum) ->
            DestinoModel.builder()
                    .destCodi(rs.getString("DESTCODI"))
                    .destDesc(rs.getString("DESTDESC"))
                    .destTipo(rs.getString("DESTTIPO"))
                    .build();

    public Optional<DestinoModel> findByCodigo(String codigo) {
        log.info("Buscando destino con código: {}", codigo);

        String sql = "SELECT DESTCODI, DESTDESC, DESTTIPO " +
                "FROM FPL.DESTINO WHERE DESTCODI = ?";

        try {
            DestinoModel destino = jdbcTemplate.queryForObject(sql, destinoRowMapper, codigo);
            return Optional.ofNullable(destino);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Destino no encontrado con código: {}", codigo);
            return Optional.empty();
        }
    }

    public List<DestinoModel> findAll() {
        log.info("Consultando todos los destinos");

        String sql = "SELECT DESTCODI, DESTDESC, DESTTIPO FROM FPL.DESTINO " +
                "ORDER BY DESTCODI";

        return jdbcTemplate.query(sql, destinoRowMapper);
    }

    public boolean existsByCodigo(String codigo) {
        log.info("Verificando existencia de destino con código: {}", codigo);

        String sql = "SELECT COUNT(*) FROM FPL.DESTINO WHERE DESTCODI = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, codigo);
        return count != null && count > 0;
    }

    public Long count() {
        log.info("Contando total de destinos");

        String sql = "SELECT COUNT(*) FROM FPL.DESTINO";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }
}