package com.example.config.security.util;


import java.util.Arrays;
import java.util.List;

public enum Role {

    CUSTOMER(Arrays.asList(Permission.READ_ALL_PROD)),
    ADMIN(Arrays.asList(Permission.SAVE_ONE_PROD, Permission.READ_ALL_PROD));

    Role(List<Permission> permissions) {
        this.permissions = permissions;
    }

    private List<Permission> permissions;


}
