package com.systemltd.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private Long subjectId;
    private String name;
    private String role;
    private String email;
    private String employeeCode;
    private String designation;
    private String department;
    private String status;
}
