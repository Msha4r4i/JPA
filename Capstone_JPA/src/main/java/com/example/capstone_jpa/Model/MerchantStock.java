package com.example.capstone_jpa.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;


    @NotNull(message = "productid must not be null")
    @Column(columnDefinition = "int not null")
    private Integer productId;

    @NotNull(message = "merchantId must not be null")
    @Column(columnDefinition = "int not null")
    private Integer merchantId;

    @NotNull(message = "stock must not be null")
    @Column(columnDefinition = "int not null")
    private Integer stock;

}
