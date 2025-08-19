package co.edu.unicauca.reportesplusAPI.posgrados.service;

import co.edu.unicauca.reportesplusAPI.posgrados.dao.DestinoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.dao.LapsoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.dao.MovimientoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.entity.LapsoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.entity.MovimientoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final MovimientoDao movimientoDao;
    private final DestinoDao destinoDao;
    private final LapsoDao lapsoDao;

    public List<MovimientoEntity> obtenerMovimientos(Integer secuencia, String vigencia, String destino) {
        // 1. Obtener el destino desde la BD
        String destinoDB = destinoDao.encontrarDestinoPorId(destino)
                .map(d -> d.getCodigo())
                .orElseThrow(() -> new IllegalArgumentException("Destino no encontrado: " + destino));

        // 2. Obtener el lapso con su fecha de inicio y fin
        LapsoEntity lapsoEntity = lapsoDao.obtenerLapsoPorSecuencia(secuencia, vigencia)
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("No se encontró lapso con secuencia %d y vigencia %s", secuencia, vigencia)
                ));

        LocalDate fechaInicio = lapsoEntity.getFechaInicio();
        LocalDate fechaFin = lapsoEntity.getFechaFin();

        // 3. Consultar los movimientos en el rango de fechas para el destino
        return movimientoDao.encontrarMovimientosPorDestinoVigenciaYSecuencia(fechaInicio, fechaFin, destinoDB);
    }
}