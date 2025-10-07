package co.edu.unicauca.reportesplusAPI.posgrados.mapper;

import co.edu.unicauca.reportesplusAPI.posgrados.entity.UsuarioDestinoEntity;
import co.edu.unicauca.reportesplusAPI.posgrados.response.UsuarioDestinoResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioDestinoMapper {
    UsuarioDestinoResponseDto toDto(UsuarioDestinoEntity entity);

    List<UsuarioDestinoResponseDto> toDtoList(List<UsuarioDestinoEntity> entities);
}
