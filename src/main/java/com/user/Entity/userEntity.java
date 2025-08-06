package com.user.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name ="usuarios")

public class userEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String lastname;
    private String email;
    private String password; //encriptada
    private String area;
}
