package com.backend.users.dto.output;

import com.backend.users.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UsuarioDtoOut {

    private Long id;
    private String name;
    private String userName;
    //private String password;
    private Boolean enabled;
    private Boolean admin;
    private LocalDate createdAt;


    private List<Rol> roles;

    @Override
    public String toString() {
        return "UsuarioDtoOut{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", userName='" + userName + '\'' +
                ", enabled=" + enabled +
                ", admin=" + admin +
                ", createdAt=" + createdAt +
                ", roles=" + roles +
                '}';
    }
}
