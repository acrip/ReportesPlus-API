package co.edu.unicauca.reportesplusAPI.posgrados.controller;

import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientoResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.response.MovimientosPosgradoResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.service.MovimientoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
@Validated
public class MovimientoController {

    private final MovimientoService movimientoService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Obtener reporte de movimientos por vigencia y lapso",
            description = "Obtiene los movimientos para un destino, vigencia y secuencia (lapso) con información de cabecera."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Movimientos encontrados",
                    content = @Content(schema = @Schema(implementation = MovimientosPosgradoResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "404", description = "Destino o lapso no encontrado")
    })
    public ResponseEntity<MovimientosPosgradoResponseDto> obtenerMovimientosPorVigenciaYLapso(
            @Parameter(description = "Secuencia (identificador del lapso)", required = true)
            @RequestParam("secuencia") @NotNull @Min(1) Integer secuencia,
            @Parameter(description = "Vigencia (año, formato AAAA)", required = true)
            @RequestParam("vigencia") @NotBlank @Pattern(regexp = "\\d{4}", message = "vigencia debe tener formato AAAA") String vigencia,
            @Parameter(description = "Destino (identificador del posgrado)", required = true)
            @RequestParam("destino") @NotBlank String destino
    ) {
        // El service ahora devuelve el DTO con headers
        MovimientosPosgradoResponseDto response = movimientoService.obtenerMovimientos(secuencia, vigencia, destino);

        // Buena práctica: 200 OK incluso si la lista de movimientos está vacía
        return ResponseEntity.ok(response);
    }

    // Manejo simple de errores de negocio lanzados por el service (e.g., destino/lapso no encontrado)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException ex) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        pd.setTitle("Recurso no encontrado");
        pd.setProperty("timestamp", Instant.now().toString());
        pd.setProperty("path", "/movimientos");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(pd);
    }
}


//    private final MovimientoService movimientoService;
//
//    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
//    @Operation(
//            summary = "Obtener reporte de movimientos por vigencia y lapso",
//            description = "Obtiene los movimientos para un destino, vigencia y secuencia (lapso)."
//    )
//    @ApiResponses({
//            @ApiResponse(responseCode = "200", description = "Movimientos encontrados",
//                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = MovimientoResponseDto.class)))),
//            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
//            @ApiResponse(responseCode = "404", description = "Destino o lapso no encontrado")
//    })
//    public ResponseEntity<List<MovimientoResponseDto>> obtenerMovimientosPorVigenciaYLapso(
//            @Parameter(description = "Secuencia (identificador del lapso)", required = true)
//            @RequestParam("secuencia") @NotNull @Min(1) Integer secuencia,
//            @Parameter(description = "Vigencia (año, formato AAAA)", required = true)
//            @RequestParam("vigencia") @NotBlank @Pattern(regexp = "\\d{4}", message = "vigencia debe tener formato AAAA") String vigencia,
//            @Parameter(description = "Destino (identificador del posgrado)", required = true)
//            @RequestParam("destino") @NotBlank String destino
//    ) {
//        // El service ya debe devolver DTOs (no entities)
//        List<MovimientoResponseDto> movimientos = movimientoService.obtenerMovimientos(secuencia, vigencia, destino);
//
//        // Buena práctica: 200 OK incluso si la lista está vacía
//        return ResponseEntity.ok(movimientos);
//    }
//
//    // Manejo simple de errores de negocio lanzados por el service (e.g., destino/lapso no encontrado)
//    @ExceptionHandler(IllegalArgumentException.class)
//    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException ex) {
//        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
//        pd.setTitle("Recurso no encontrado");
//        pd.setProperty("timestamp", Instant.now().toString());
//        pd.setProperty("path", "/movimientos");
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(pd);
//    }
//}