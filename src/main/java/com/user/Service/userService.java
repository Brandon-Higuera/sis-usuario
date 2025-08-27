package com.user.Service;

import com.user.Entity.userEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public interface userService {

    public userEntity createUser(userEntity user);

    public List<userEntity> getAllActiveUser();

    public userEntity getUserById(Long id);

    public Object findByArea(String area);

    public userEntity patchUser(Long id, Map<String, Object> updates);

    void softDeletedUser(Long id);
}
