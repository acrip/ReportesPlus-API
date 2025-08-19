package co.edu.unicauca.reportesplusAPI.posgrados.controller;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.MovimientoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.service.MovimientoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping
    @Operation(
            summary = "Obtener reporte de movimientos por vigencia y lapso",
            description = "Obtiene los movimientos para un destino, vigencia y secuencia (lapso)."
    )
    @ApiResponse(responseCode = "200", description = "Movimientos encontrados",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = MovimientoEntity.class)))
    @ApiResponse(responseCode = "404", description = "No se encontraron movimientos")
    public ResponseEntity<List<MovimientoEntity>> obtenerMovimientosPorVigenciaYLapso(
            @Parameter(description = "Secuencia (identificador del lapso)", required = true)
            @RequestParam("secuencia") Integer secuencia,
            @Parameter(description = "Vigencia (año)", required = true)
            @RequestParam("vigencia") String vigencia,
            @Parameter(description = "Destino (identificador del posgrado)", required = true)
            @RequestParam("destino") String destino) {

        List<MovimientoEntity> movimientos = movimientoService.obtenerMovimientos(secuencia, vigencia, destino);

        if (movimientos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(movimientos);
    }
}