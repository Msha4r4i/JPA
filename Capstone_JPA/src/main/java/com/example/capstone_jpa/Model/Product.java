package com.example.capstone_jpa.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @NotEmpty(message = "name must not be empty")
    @Size(min = 4, message = "name must be at least 4 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String name ;

    @NotNull(message = "price must not be null ")
    @Positive(message = "Price must be a positive number")
    @Column(columnDefinition = "double not null")
    private Double price;

    @NotEmpty(message = "categoryId must not be empty")
    @Column(columnDefinition = "varchar(30) not null")
    private String categoryId;

    private Boolean ageRestricted = false;
    private Boolean hasWarranty = false;

}
