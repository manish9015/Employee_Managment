package com.moonsatck.democrud.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeResponse {

    private String id;
    private String name;
    private String email;
    private String password;
}
