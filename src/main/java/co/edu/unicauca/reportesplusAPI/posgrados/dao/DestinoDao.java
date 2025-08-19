package co.edu.unicauca.reportesplusAPI.posgrados.dao;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.DestinoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DestinoDao {

    private final JdbcTemplate jdbcTemplate;

    public Optional<DestinoEntity> encontrarDestinoPorId(String id) {
        String sql = "SELECT DESTCODI, DESTDESC, DESTESTA FROM DESTINO WHERE DESTCODI = ?";
        try {
            DestinoEntity destino = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> DestinoEntity.builder()
                            .codigo(rs.getString("DESTCODI"))
                            .descripcion(rs.getString("DESTDESC"))
                            .estado(rs.getString("DESTESTA"))
                            .build(),
                    id
            );
            return Optional.ofNullable(destino);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public List<DestinoEntity> encontrarTodosLosDestinos() {
        String sql = "SELECT DESTCODI, DESTDESC, DESTESTA FROM DESTINO WHERE DESTCODI LIKE '140%'";
        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> DestinoEntity.builder()
                        .codigo(rs.getString("DESTCODI"))
                        .descripcion(rs.getString("DESTDESC"))
                        .estado(rs.getString("DESTESTA"))
                        .build()
        );
    }
}