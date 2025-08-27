package com.user.Service.Impl;

import com.user.Repository.userRepository;
import com.user.Service.userService;
import com.user.Entity.userEntity;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class userServiceImpl implements userService {

    @Autowired
    private userRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public userServiceImpl(userRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public userEntity createUser(userEntity user){
        //Encripta la contraseña
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public List<userEntity> getAllActiveUser(){
        return userRepository.findByDeletedAtIsNull();
    }

    @Override
    public userEntity getUserById(Long id){
        Optional<userEntity> userOptional = userRepository.findById(id);
        return userOptional.get();
    }

    @Override
    public Object findByArea(String area){
        List<userEntity> userList = userRepository.findByArea(area);
        if(userList.isEmpty()){
            return "No se encontraron usuarios con ese area " + area;
        }else {
            return userList;
        }
    }

    @Override
    public void softDeletedUser(Long id){
        Optional<userEntity> user = userRepository.findById(id);

        if(user.isEmpty()){
            throw new EntityNotFoundException("Usuario no encontrado");
        }

        userEntity userEntity = user.get();

        if(userEntity.getDeletedAt() != null){
            throw new IllegalStateException("El usuario ya está eliminado");
        }

        userEntity.setDeletedAt(LocalDateTime.now());
        userRepository.save(userEntity);
    }

    @Override
    public userEntity patchUser(Long id, Map<String, Object> updates) {
        userEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));

        updates.forEach((key, value) -> {
            switch (key) {
                case "name":
                    existingUser.setName((String) value);
                    break;
                case "lastname":
                    existingUser.setLastname((String) value);
                    break;
                // agrega más campos según tu entidad
            }
        });

        return userRepository.save(existingUser);
    }
}
