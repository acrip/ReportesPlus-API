package co.edu.unicauca.reportesplusAPI.movimientos.ingresos;

import co.edu.unicauca.reportesplusAPI.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class IngresoService {

    private final IngresoDao ingresoDao;

    @Transactional(readOnly = true)
    public List<IngresoResponseDTO> findAll(String destino, String vigencia, String secuencia) {
        log.info("Obteniendo ingresos por código: {}", destino);

        List<IngresoModel> ingresos = ingresoDao.findAll(destino, vigencia, secuencia)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontraron descuentos para el destino con código: " + destino
                ));

        return ingresos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    private IngresoResponseDTO convertirADTO(IngresoModel ingreso) {
        return IngresoResponseDTO.builder()
                .modetido(ingreso.getModetido())
                .modenume(ingreso.getModenume())
                .modefech(ingreso.getModefech())
                .modecumo(ingreso.getModecumo())
                .modeterc(ingreso.getModeterc())
                .modenomb(ingreso.getModenomb())
                .modeobse(ingreso.getModeobse())
                .modevalo(ingreso.getModevalo())
                .build();
    }
}