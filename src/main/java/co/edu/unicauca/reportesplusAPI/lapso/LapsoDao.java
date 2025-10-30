package co.edu.unicauca.reportesplusAPI.lapso;

import co.edu.unicauca.reportesplusAPI.destino.DestinoModel;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LapsoDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<LapsoModel> LapsoRowMapper = (rs, rowNum) ->
            LapsoModel.builder()
                    .fechaInicio(rs.getDate("LAPSFEIN").toLocalDate())
                    .fechaFin(rs.getDate("LAPSFEFI").toLocalDate())
                    .build();

    public Optional<LapsoModel> obtenerFechasPorLapso(String vigencia, String secuencia) {
        String sql = "SELECT LAPSSECU, LAPSPERI, LAPSFEIN, LAPSFEFI " +
                "FROM LAPSO WHERE LAPSSECU = ? AND LAPSPERI = ?";
        try {
            LapsoModel lapso = jdbcTemplate.queryForObject(
                    sql,
                    LapsoRowMapper,
                    secuencia, vigencia
            );
            return Optional.ofNullable(lapso);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

//    public Optional<LapsoModel> obtenerLapsoPorSecuencia(Integer secuencia, String vigencia) {
//        String sql = "SELECT LAPSSECU, LAPSPERI, LAPSFEIN, LAPSFEFI " +
//                "FROM LAPSO WHERE LAPSSECU = ? AND LAPSPERI = ?";
//
//        try {
//            LapsoModel lapso = jdbcTemplate.queryForObject(
//                    sql,
//                    (rs, rowNum) -> LapsoModel.builder()
//                            .secuencia(rs.getInt("LAPSSECU"))
//                            .periodo(rs.getString("LAPSPERI"))
//                            .fechaInicio(rs.getDate("LAPSFEIN").toLocalDate())
//                            .fechaFin(rs.getDate("LAPSFEFI").toLocalDate())
//                            .build(),
//                    secuencia, vigencia
//            );
//            return Optional.ofNullable(lapso);
//        } catch (EmptyResultDataAccessException e) {
//            return Optional.empty();
//        }
//    }
}