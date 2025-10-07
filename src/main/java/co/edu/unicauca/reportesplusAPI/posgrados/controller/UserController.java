package co.edu.unicauca.reportesplusAPI.posgrados.controller;

import co.edu.unicauca.reportesplusAPI.posgrados.response.UserResponseDto;
import co.edu.unicauca.reportesplusAPI.posgrados.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable String id) {
        UserResponseDto userDetail = userService.getUserById(id);
        return ResponseEntity.ok(userDetail);
    }
}