package co.edu.unicauca.reportesplusAPI.movimientos.descuentos;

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
public class DescuentoService {

    private final DescuentoDao descuentoDao;

    @Transactional(readOnly = true)
    public List<DescuentoResponseDTO> findAll(String codigo, String vigencia, String secuencia) {
        log.info("Obteniendo descuento por destino: {}", codigo);

        List<DescuentoModel> descuentos = descuentoDao.findAll(codigo, vigencia, secuencia)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontraron descuentos para el destino con código: " + codigo
                ));
        return descuentos.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    private DescuentoResponseDTO convertirADTO(DescuentoModel descuento) {
        return DescuentoResponseDTO.builder()
                .modetido(descuento.getModetido())
                .modenume(descuento.getModenume())
                .modefech(descuento.getModefech())
                .modecumo(descuento.getModecumo())
                .modeterc(descuento.getModeterc())
                .modenomb(descuento.getModenomb())
                .modeobse(descuento.getModeobse())
                .modevalo(descuento.getModevalo())
                .build();
    }
}