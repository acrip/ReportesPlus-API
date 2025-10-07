package co.edu.unicauca.reportesplusAPI.posgrados.dao;

import co.edu.unicauca.reportesplusAPI.posgrados.response.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class UserDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Optional<UserResponseDto> getUserById(String user) {
        String sql = """
            SELECT 
                U.ID_USUARIO, 
                U.ID_ROL, 
                LISTAGG(UD.ID_DESTINO, ',') WITHIN GROUP (ORDER BY UD.ID_DESTINO) as DESTINOS 
            FROM REPORTESPLUS.USUARIODESTINO UD 
            INNER JOIN REPORTESPLUS.USUARIO U ON U.ID_USUARIO = UD.ID_USUARIO 
            WHERE U.ID_USUARIO = ? 
            GROUP BY U.ID_USUARIO, U.ID_ROL 
        """;
        try {
            UserResponseDto dto = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        UserResponseDto response = new UserResponseDto();

                        response.setUser(rs.getString("ID_USUARIO"));  // O getString si es String
                        response.setRol(rs.getLong("ID_ROL"));

                        String destinosStr = rs.getString("DESTINOS");
                        if (destinosStr != null && !destinosStr.isEmpty()) {
                            response.setDestino(Arrays.asList(destinosStr.split(",")));
                        } else {
                            response.setDestino(new ArrayList<>());
                        }

                        return response;
                    },
                    user
            );
            return Optional.ofNullable(dto);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }
}
