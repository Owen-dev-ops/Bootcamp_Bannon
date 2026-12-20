package com.example.cardealershipapi.entities;

import jakarta.persistence.*;
import jakarta.validation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Table(name = "dealerships")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Dealership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dealershipId;

    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 50, message = "Dealership name should be between 1 and 50 characters")
    @Column
    private String name;

    @NotBlank(message = "Address is required")
    @Size(min = 1, max = 50, message = "Dealership name should be between 1 and 100 characters")
    @Column
    private String address;

    @NotBlank(message = "Phone is required")
    @Size(min = 1, max = 12, message = "Phone number name should be be 12 characters")
    @Column
    private String phone;
}
