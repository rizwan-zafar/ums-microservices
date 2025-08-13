
package com.systemltd.entities;

import com.systemltd.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long subjectId;
    private String name;
    private String email;
    private String password;
    private String employeeCode;
    private String designation;
    private String department;
    private String phoneNumber;
    private String address;
    private LocalDate dateOfJoining;
    private Double salary;
    private String status;
    @Enumerated(EnumType.STRING)
    private Role role;
}