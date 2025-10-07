package co.edu.unicauca.reportesplusAPI.posgrados.service;

import co.edu.unicauca.reportesplusAPI.posgrados.dao.DestinoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.dao.LapsoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.dao.MovimientoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.entity.DestinoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.entity.LapsoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.mapper.MovimientoMapper;
import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientoResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientosPosgradoResponseDto;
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
    private final MovimientoMapper movimientoMapper;

    public MovimientosPosgradoResponseDto obtenerMovimientos(Integer secuencia, String vigencia, String destino) {
        // 1. Validar destino
        DestinoEntity destinoEntity = destinoDao.encontrarDestinoPorId(destino)
                .orElseThrow(() -> new IllegalArgumentException("Destino no encontrado: " + destino));

        String destinoDB = destinoEntity.getCodigo();

        // 2. Validar lapso
        LapsoEntity lapsoEntity = lapsoDao.obtenerLapsoPorSecuencia(secuencia, vigencia)
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("No se encontró lapso con secuencia %d y vigencia %s", secuencia, vigencia)
                ));

        LocalDate fechaInicio = lapsoEntity.getFechaInicio();
        LocalDate fechaFin = lapsoEntity.getFechaFin();

        // 3. Obtener entities desde DAO
        var movimientosEntities = movimientoDao.encontrarMovimientosPorDestinoVigenciaYSecuencia(
                fechaInicio, fechaFin, destinoDB
        );

        // 4. Mapear a DTOs
        List<MovimientoResponseDto> movimientosDtos = movimientoMapper.toDtoList(movimientosEntities);

        // 5. Construir respuesta completa con headers
        return MovimientosPosgradoResponseDto.builder()
                .nombrePosgrado(destinoEntity.getDescripcion())
                .fechaInicio(fechaInicio)
                .fechaFin(fechaFin)
                .movimientos(movimientosDtos)
                .movimientosIngresos(movimientosDtos)
                .movimientosEgresos(movimientosDtos)
                .movimientosDescuentos(movimientosDtos)
                .build();
    }
//
//    // Mantener el metodo original para compatibilidad hacia atrás (opcional)
//    public List<MovimientoResponseDto> obtenerMovimientosSinHeader(Integer secuencia, String vigencia, String destino) {
//        return obtenerMovimientos(secuencia, vigencia, destino).getMovimientos();
//    }


//        // 1. Validar destino
//        String destinoDB = destinoDao.encontrarDestinoPorId(destino)
//                .map(d -> d.getCodigo()) // o d.getDescripcion() según lo que use la consulta
//                .orElseThrow(() -> new IllegalArgumentException("Destino no encontrado: " + destino));
//
//        // 2. Validar lapso
//        LapsoEntity lapsoEntity = lapsoDao.obtenerLapsoPorSecuencia(secuencia, vigencia)
//                .orElseThrow(() -> new IllegalArgumentException(
//                        String.format("No se encontró lapso con secuencia %d y vigencia %s", secuencia, vigencia)
//                ));
//
//        LocalDate fechaInicio = lapsoEntity.getFechaInicio();
//        LocalDate fechaFin = lapsoEntity.getFechaFin();
//
//        // 3. Obtener entities desde DAO
//        var movimientosEntity = movimientoDao.encontrarMovimientosPorDestinoVigenciaYSecuencia(
//                fechaInicio, fechaFin, destinoDB
//        );
//
//        // 4. Mapear a DTOs
//        return movimientoMapper.toDtoList(movimientosEntity);
//    }
}