package co.edu.unicauca.reportesplusAPI.lapso;

import co.edu.unicauca.reportesplusAPI.destino.DestinoDao;
import co.edu.unicauca.reportesplusAPI.destino.DestinoModel;
import co.edu.unicauca.reportesplusAPI.destino.DestinoResponseDTO;
import co.edu.unicauca.reportesplusAPI.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class LapsoService {
    private final LapsoDao lapsoDao;

    @Transactional(readOnly = true)
    public LapsoResponseDTO obtenerFechas(String vigencia, String secuencia) {
        log.info("Obteniendo fechas por vigencia y lapso.");

        LapsoModel lapso = lapsoDao.obtenerFechasPorLapso(vigencia, secuencia)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existen fechas registradas para la vigencia y secuencia proporcionadas"));

        return convertirADTO(lapso);
    }

    private LapsoResponseDTO convertirADTO(LapsoModel lapso) {
        return LapsoResponseDTO.builder()
                .fechaInicio(lapso.getFechaInicio())
                .fechaFin(lapso.getFechaFin())
                .build();
    }




}
