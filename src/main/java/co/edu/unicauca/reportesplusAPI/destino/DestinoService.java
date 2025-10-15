package co.edu.unicauca.reportesplusAPI.destino;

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
public class DestinoService {

    private final DestinoDao destinoDao;

    @Transactional(readOnly = true)
    public DestinoResponseDTO obtenerDestinoPorCodigo(String codigo) {
        log.info("Obteniendo destino por código: {}", codigo);

        DestinoModel destino = destinoDao.findByCodigo(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Destino no encontrado con código: " + codigo
                ));

        return convertirADTO(destino);
    }

    @Transactional(readOnly = true)
    public List<DestinoResponseDTO> obtenerTodosLosDestinos() {
        log.info("Obteniendo todos los destinos");

        return destinoDao.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean existeDestino(String codigo) {
        log.info("Verificando existencia de destino: {}", codigo);
        return destinoDao.existsByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public Long contarDestinos() {
        log.info("Contando total de destinos");
        return destinoDao.count();
    }

    private DestinoResponseDTO convertirADTO(DestinoModel destino) {
        return DestinoResponseDTO.builder()
                .destCodi(destino.getDestCodi())
                .destDesc(destino.getDestDesc())
                .destTipo(destino.getDestTipo())
                .build();
    }
}