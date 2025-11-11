package com.moonsatck.democrud.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeRequest {

    private String id;
    private String name;
    private String email;
    private String password;
}
