package co.edu.unicauca.reportesplusAPI.movimientos;
import co.edu.unicauca.reportesplusAPI.destino.DestinoDao;
import co.edu.unicauca.reportesplusAPI.destino.DestinoModel;
import co.edu.unicauca.reportesplusAPI.destino.DestinoResponseDTO;
import co.edu.unicauca.reportesplusAPI.destino.DestinoService;
import co.edu.unicauca.reportesplusAPI.exception.ResourceNotFoundException;
import co.edu.unicauca.reportesplusAPI.lapso.LapsoResponseDTO;
import co.edu.unicauca.reportesplusAPI.lapso.LapsoService;
import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoModel;
import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoResponseDTO;
import co.edu.unicauca.reportesplusAPI.movimientos.descuentos.DescuentoService;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoModel;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoResponseDTO;
import co.edu.unicauca.reportesplusAPI.movimientos.ingresos.IngresoService;
import co.edu.unicauca.reportesplusAPI.permisos.PermisoResponseDTO;
import co.edu.unicauca.reportesplusAPI.usuario.UsuarioDao;
import co.edu.unicauca.reportesplusAPI.usuario.UsuarioModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final DestinoService destinoService;
    private final LapsoService lapsoService;
    private final IngresoService ingresoService;
    private final DescuentoService descuentoService;

    //Obtener los datos propios del destino al cual se le estan causando los movimientos
    //Obtener los movimientos de ingresos del destino
    //Calcular la suma total de movimientos ingresos
    //Obtener los movimientos de descuentos del destino
    //Obtener la suma total de movimientos descuentos
    //El JSON a retornar debe cunmplir con la siguiente estructura:
//    public class MovimientoResponseDTO {
//        private LocalDateTime fechaInicio;  listo
//        private LocalDateTime fechaFin;   listo
//        private String codigoPosgrado;   listo
//        private String nombrePosgrado;   listo
//        private List<IngresoModel> ingresos;  on the way...
//        private int totalIngresos;
//        private List<DescuentoModel> descuentos;
//        private int totalDescuentos;
//    }

    @Transactional(readOnly = true)
    public MovimientoResponseDTO obtenerMovimientos(String destino, String vigencia, String secuencia) {
        log.info("Obteniendo movimientos del destino: {}", destino);

        //PASO 1: Obtener los datos propios del destino al cual se le estan causando los movimientos

        DestinoResponseDTO destinoResult = destinoService.obtenerDestinoPorCodigo(destino);
        //De aqui se obtiene el nombre del destino (posgrado)
        // pendiente actualizar la obtencion del dato desttipo, esta consumiendo el valor de otra columna

        //Se procede a obtener las fechas de inicio y fin del lapso seleccionado

        LapsoResponseDTO lapsoResult = lapsoService.obtenerFechas(vigencia, secuencia);

        //Obtener los ingresos

        //Listo, DAO de ingresos arreglado
        //Preparando el servicio de ingresos dado que siguen la misma estructura de los decuentos
        List<IngresoResponseDTO> ingresos = ingresoService.findAll(destino, vigencia, secuencia);
        //Hay que proceder con la suma de los ingresos
        int totalIngresos = ingresos.stream()
                .mapToInt(IngresoResponseDTO::getModevalo)
                .sum();
        //Listo, ya tenemos ingresos, procedamos con los descuentos

        List<DescuentoResponseDTO> descuentos = descuentoService.findAll(destino, vigencia, secuencia);
        int totalDescuentos = descuentos.stream()
                .mapToInt(DescuentoResponseDTO::getModevalo)
                .sum();
        // Y listo, con eso ya tenemos los descuentos

        // Procedemos con el armado del objeto a retornar

        return MovimientoResponseDTO.builder()
                .fechaInicio(lapsoResult.getFechaInicio())
                .fechaFin(lapsoResult.getFechaFin())
                .codigoPosgrado(destinoResult.getDestCodi())
                .nombrePosgrado(destinoResult.getDestDesc())
                .totalIngresos(totalIngresos)
                .totalDescuentos(totalDescuentos)
                .ingresos(ingresos)
                .descuentos(descuentos)
                .build();
        //Que cochinada de codigo, de momento necesito que funcione, luego pago la deuda tecnica
    }

    //El JSON a retornar debe cunmplir con la siguiente estructura:
//    public class MovimientoResponseDTO {
//        private LocalDateTime fechaInicio;  listo
//        private LocalDateTime fechaFin;   listo
//        private String codigoPosgrado;   listo
//        private String nombrePosgrado;   listo
//        private List<IngresoModel> ingresos;  on the way...
//        private int totalIngresos;
//        private List<DescuentoModel> descuentos;
//        private int totalDescuentos;
//    }




}