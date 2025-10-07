package co.edu.unicauca.reportesplusAPI.posgrados.controller;

import co.edu.unicauca.reportesplusAPI.posgrados.response.DestinoResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.service.DestinoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.NotBlank;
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
@RequestMapping("/destinos")
@RequiredArgsConstructor
@Validated
public class DestinoController {

    private final DestinoService destinoService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Obtener lista de destinos",
            description = "Obtiene todos los destinos cuyo código inicia por '140'."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de destinos obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = DestinoResponseDto.class)))
    })
    public ResponseEntity<List<DestinoResponseDto>> obtenerTodosLosDestinos() {
        return ResponseEntity.ok(destinoService.obtenerTodosLosDestinos());
    }

//    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
//    @Operation(
//            summary = "Obtener un destino por su código",
//            description = "Busca un destino en base de datos por su identificador (código)."
//    )
//    @ApiResponses({
//            @ApiResponse(responseCode = "200", description = "Destino encontrado",
//                    content = @Content(schema = @Schema(implementation = DestinoResponseDto.class))),
//            @ApiResponse(responseCode = "400", description = "Parámetro inválido"),
//            @ApiResponse(responseCode = "404", description = "Destino no encontrado")
//    })
//    public ResponseEntity<DestinoResponseDto> obtenerDestinoPorId(
//            @Parameter(description = "Código del destino", required = true)
//            @RequestParam("codigo") @NotBlank String codigo
//    ) {
//        return destinoService.obtenerDestinoPorId(codigo)
//                .map(ResponseEntity::ok)
//                .orElseThrow(() -> new IllegalArgumentException("Destino con código " + codigo + " no encontrado"));
//    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException ex) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        pd.setTitle("Recurso no encontrado");
        pd.setProperty("timestamp", Instant.now().toString());
        pd.setProperty("path", "/api/destinos/buscar");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(pd);
    }
}