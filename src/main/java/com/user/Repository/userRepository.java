package com.user.Repository;

import com.user.Entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface userRepository extends JpaRepository<userEntity, Long> {
    List<userEntity> findByArea(String area);
    List<userEntity>findByDeletedAtIsNull();
    }

