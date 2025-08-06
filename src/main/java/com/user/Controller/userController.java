package com.user.Controller;

import com.user.Entity.userEntity;
import com.user.Service.Impl.userServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api")
public class userController {

    @Autowired
    private userServiceImpl userService;

    @PostMapping("/user/crear")
    public userEntity createUser(@RequestBody userEntity user){
        return userService.createUser(user);
    }
    @GetMapping("/user")
    public List<userEntity> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/user/{id}")
    public userEntity getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @GetMapping(value = "/user", params = "area")
    public ResponseEntity<?> getPorArea(@RequestParam String area) {
        Object resultado = userService.findByArea(area);

        if (resultado instanceof String) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(resultado);
        } else {
            return ResponseEntity.ok(resultado);
        }
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("Usuario eliminado exitosamente.");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado.");
        }
    }
}
