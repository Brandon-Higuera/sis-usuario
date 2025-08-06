package com.user.Service.Impl;

import com.user.Repository.userRepository;
import com.user.Service.userService;
import com.user.Entity.userEntity;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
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
    public List<userEntity> getAllUser(){
        return userRepository.findAll();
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
    public void deleteUser(Long id) {
        Optional<userEntity> user = userRepository.findById(id);

        if (user.isPresent()) {
            userRepository.deleteById(id);
        } else {
            // Lanzamos excepción si no existe
            throw new EntityNotFoundException("Usuario no encontrado");
        }
    }

    @Override
    public  userEntity updateUser(Long id, userEntity user){
        if(userRepository.existsById(id)){
            userRepository.save(user);
        }
        return null;
    }
}
