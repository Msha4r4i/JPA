package com.example.capstone_jpa.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "username must not be empty")
    @Size(min = 6,message =" have to be more than 6 length long" )
    @Column(columnDefinition = "varchar(35) not null")
    private String username;

    @NotEmpty(message = "password must not be empty ")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$", message = "Password must be at least 6 characters long and contain both letters and digits")
    @Column(columnDefinition = "varchar(50) not null")
    private String password;

    @NotEmpty(message = "email must not be empty")
    @Email(message = "must be valid email")
    @Column(columnDefinition = "varchar(50) not null")
    private String email;

    @NotEmpty(message = "role must not be empty")
    @Pattern(regexp ="^(Admin|Customer)$", message = "role must be either 'Admin' or 'Customer'")
    @Column(columnDefinition = "varchar(15) not null")
    private String role;

    @NotNull(message = "balance must not be null")
    @Positive(message = "balance have to be positive")
    @Column(columnDefinition = "double not null")
    private Double balance;

    @NotNull(message = "totalSpent must not be null")
    @Column(columnDefinition = "double not null")
    private Double totalSpent;

    @Min(value = 0,message = " age must be positive")
    @Column(columnDefinition = "int not null")
    private Integer age;
}
