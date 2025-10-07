package co.edu.unicauca.reportesplusAPI.posgrados.service;

import co.edu.unicauca.reportesplusAPI.posgrados.dao.UserDao;
import co.edu.unicauca.reportesplusAPI.posgrados.response.UserResponseDto;
import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserDao userDAO;

    public UserResponseDto getUserById(String userId) {
        return userDAO.getUserById(userId)
                .orElseThrow(() -> new OpenApiResourceNotFoundException("Usuario no encontrado: " + userId));
    }
}