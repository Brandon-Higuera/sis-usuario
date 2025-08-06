package com.user.Service;

import com.user.Entity.userEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public interface userService {

    public userEntity createUser(userEntity user);

    public List<userEntity> getAllUser();

    public userEntity getUserById(Long id);

    public Object findByArea(String area);

    public void deleteUser(Long id);

    public  userEntity updateUser(Long id, userEntity user);
}
