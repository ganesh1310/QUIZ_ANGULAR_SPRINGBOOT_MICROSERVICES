package com.example.AUTH_SERVICE.Model;

import lombok.Getter;
import lombok.Setter;

public class UserDTO {
    @Setter
    @Getter
    private String username;
    @Setter
    @Getter
    private String password;
    @Getter
    @Setter
    private String email;

}

