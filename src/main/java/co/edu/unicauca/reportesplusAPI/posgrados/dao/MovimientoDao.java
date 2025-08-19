package co.edu.unicauca.reportesplusAPI.posgrados.dao;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.MovimientoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class MovimientoDao {

    private final JdbcTemplate jdbcTemplate;

    public List<MovimientoEntity> encontrarMovimientosPorDestinoVigenciaYSecuencia(LocalDate fechaInicio, LocalDate fechaFin, String destino) {
        String sql = "SELECT M.MODETIDO, M.MODENUME, M.MODEFECH, M.MODECUMO, " +
                "M.MODETERC, T.TERCDESC, M.MODEOBSE, M.MODEVALO " +
                "FROM MOVIDOEJ M " +
                "JOIN TERCERO T ON M.MODETERC = T.TERCCODI " +
                "WHERE M.MODEDEST = ? " +
                "AND M.MODEFECH BETWEEN ? AND ?";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> MovimientoEntity.builder()
                        .tipoDocumento(rs.getString("MODETIDO"))
                        .idMovimiento(rs.getInt("MODENUME"))
                        .fechaMovimiento(rs.getDate("MODEFECH").toLocalDate())
                        .cuentaMovimiento(rs.getString("MODECUMO"))
                        .observacion(rs.getString("MODEOBSE"))
                        .idTercero(rs.getInt("MODETERC"))
                        .tercero(rs.getString("TERCDESC"))
                        .valorMovimiento(rs.getBigDecimal("MODEVALO"))
                        .build(),
                destino, fechaInicio, fechaFin
        );
    }
}