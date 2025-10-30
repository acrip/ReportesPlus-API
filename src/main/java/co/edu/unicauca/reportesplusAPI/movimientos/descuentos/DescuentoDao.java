package co.edu.unicauca.reportesplusAPI.movimientos.descuentos;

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
public class DescuentoDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<DescuentoModel> descuentoRowMapper = (rs, rowNum) ->
            DescuentoModel.builder()
                    .modetido(rs.getString("MODETIDO"))
                    .modenume(rs.getString("MODENUME"))
                    .modefech(rs.getDate("MODEFECH").toLocalDate())
                    .modecumo(rs.getString("MODECUMO"))
                    .modeterc(rs.getString("MODETERC"))
                    .modenomb(rs.getString("MODENOMB"))
                    .modeobse(rs.getString("MODEOBSE"))
                    .modevalo(rs.getInt("MODEVALO"))
                    .build();

    public Optional<List<DescuentoModel>> findAll(String destino, String vigencia, String secuencia) {
        log.info("Buscando descuentos del posgrado con código: {}", destino);

        String sql = "SELECT M.MODETIDO, M.MODENUME, M.MODEFECH, M.MODECUMO, M.MODETERC, " +
                "T.TERCDESC AS MODENOMB, M.MODEOBSE, M.MODEVALO " +
                "FROM MOVIDOEJ M " +
                "JOIN TERCERO t ON m.MODETERC = t.TERCCODI " +
                "WHERE M.MODEDEST = ? " +
                "AND M.MODETIMO = 62 " +
                "AND M.MODETIDO IN ('D802','D803') " +
                "AND M.MODEFECH BETWEEN (SELECT LP.LAPSFEIN FROM LAPSO LP WHERE LP.LAPSSECU = ? AND LP.LAPSPERI = ?) " +
                "AND (SELECT LP.LAPSFEFI FROM LAPSO LP WHERE LP.LAPSSECU = ? AND LP.LAPSPERI = ?)";

        try {
            List<DescuentoModel> descuentos = jdbcTemplate.query(sql, descuentoRowMapper, destino, secuencia, vigencia ,secuencia, vigencia);
            if (descuentos.isEmpty()) {
                log.warn("No se encontraron ingresos para el destino con código: {}", destino);
                return Optional.empty();
            }
            return Optional.of(descuentos);
        } catch (EmptyResultDataAccessException e) {
            log.warn("No se encontraron descuentos para el destino con código: {}", destino);
            return Optional.empty();
        }
    }
}