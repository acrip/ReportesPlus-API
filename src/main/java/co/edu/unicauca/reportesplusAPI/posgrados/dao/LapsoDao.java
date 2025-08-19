package co.edu.unicauca.reportesplusAPI.posgrados.dao;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.LapsoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LapsoDao {

    private final JdbcTemplate jdbcTemplate;

    public Optional<LapsoEntity> obtenerLapsoPorSecuencia(Integer secuencia, String vigencia) {
        String sql = "SELECT LAPSSECU, LAPSPERI, LAPSFEIN, LAPSFEFI " +
                "FROM LAPSO WHERE LAPSSECU = ? AND LAPSPERI = ?";

        try {
            LapsoEntity lapso = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> LapsoEntity.builder()
                            .secuencia(rs.getInt("LAPSSECU"))
                            .periodo(rs.getString("LAPSPERI"))
                            .fechaInicio(rs.getDate("LAPSFEIN").toLocalDate())
                            .fechaFin(rs.getDate("LAPSFEFI").toLocalDate())
                            .build(),
                    secuencia, vigencia
            );
            return Optional.ofNullable(lapso);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }
}