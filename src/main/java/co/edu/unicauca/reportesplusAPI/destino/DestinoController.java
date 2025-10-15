package co.edu.unicauca.reportesplusAPI.destino;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/destinos")
@RequiredArgsConstructor
public class DestinoController {

    private final DestinoService destinoService;

    @GetMapping("/{codigo}")
    public ResponseEntity<DestinoResponseDTO> obtenerDestinoPorCodigo(
            @PathVariable String codigo) {
        log.info("GET /destinos/{} - Obtener destino por código", codigo);

        DestinoResponseDTO response = destinoService.obtenerDestinoPorCodigo(codigo);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<DestinoResponseDTO>> obtenerTodosLosDestinos() {
        log.info("GET /destinos - Obtener todos los destinos");

        List<DestinoResponseDTO> response = destinoService.obtenerTodosLosDestinos();

        return ResponseEntity.ok(response);
    }
}