package co.edu.unicauca.reportesplusAPI.posgrados.service;

import co.edu.unicauca.reportesplusAPI.posgrados.dao.DestinoDao;
import co.edu.unicauca.reportesplusAPI.posgrados.mapper.DestinoMapper;
import co.edu.unicauca.reportesplusAPI.posgrados.response.DestinoResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class DestinoService {

    private final DestinoDao destinoDao;
    private final DestinoMapper destinoMapper;

    public Optional<DestinoResponseDto> obtenerDestinoPorId(String id) {
        return destinoDao.encontrarDestinoPorId(id)
                .map(destinoMapper::toDto);
    }

    public List<DestinoResponseDto> obtenerTodosLosDestinos() {
        return destinoMapper.toDtoList(destinoDao.encontrarTodosLosDestinos());
    }
}