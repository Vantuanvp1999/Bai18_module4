package com.thuchanh2.model.dto;

import com.thuchanh2.model.Role;
import lombok.*;


import java.util.Set;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private Set<Role> roles;
}
