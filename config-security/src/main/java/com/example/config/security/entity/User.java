package com.example.config.security.entity;

import com.example.config.security.util.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Null;

@Entity
@Table(name = "\"user\"")
public class User {


    public User(Long id, String username, String name, String password, Role rol) {
        this.id = id;
        this.username = username;
        this.name = name;
        this.password = password;
        this.rol = rol;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Null
    private Long id;

    private String username;
    private String name;


    private String password;

    @Enumerated(EnumType.STRING)
    private Role rol;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRol() {
        return rol;
    }

    public void setRol(Role rol) {
        this.rol = rol;
    }
}
