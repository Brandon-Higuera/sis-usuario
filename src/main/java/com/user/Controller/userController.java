package com.user.Controller;

import com.user.Entity.userEntity;
import com.user.Service.Impl.userServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class userController {

    @Autowired
    private userServiceImpl userService;

    @PostMapping("/user/crear")
    public userEntity createUser(@RequestBody userEntity user){
        return userService.createUser(user);
    }

    @GetMapping("/user")
    public List<userEntity> getAllActiveUser(){
        return userService.getAllActiveUser();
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

    @DeleteMapping("/user/eliminar/{id}")
    public  ResponseEntity<String> softDeletedUser(@PathVariable Long id){
        try{
            userService.softDeletedUser(id);
            return ResponseEntity.ok("Usuario Eliminado de Manera Exitosa....");
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario No encontrado");
        }catch (IllegalStateException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Usuario ya se encuentra eliminado");
        }
    }

    @PatchMapping("/user/actualizar/{id}")
    public ResponseEntity<userEntity> patchUser(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        userEntity updatedUser = userService.patchUser(id, updates);
        return ResponseEntity.ok(updatedUser);
    }
}
