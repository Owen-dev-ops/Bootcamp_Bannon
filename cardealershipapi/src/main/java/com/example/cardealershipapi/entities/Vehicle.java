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
@Table(name = "vehicles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Vehicle {
    @Id
    @Size(min = 1, max = 17, message = "Vin should be between 1 and 17 characters")
    @Column
    private String vin;

    @NotNull(message = "DealershipId is required")
    @Column
    private Integer dealershipId;

    @NotNull(message = "Year is required")
    @Positive(message = "Year should be above 0")
    @Column
    private Long year;

    @NotBlank(message = "Make is required")
    @Size(min = 1, max = 50, message = "Make should be between 1 and 50 characters")
    @Column
    private String make;

    @NotBlank(message = "Model is required")
    @Size(min = 1, max = 50, message = "Model should be between 1 and 50 characters")
    @Column
    private String model;

    @NotBlank(message = "Vehicle Type is required")
    @Size(min = 1, max = 50, message = "Vehicle Type should be between 1 and 50 characters")
    @Column
    private String vehicleType;

    @NotBlank(message = "Color is required")
    @Size(min = 1, max = 50, message = "Color should be between 1 and 50 characters")
    @Column
    private String color;

    @NotNull(message = "Odometer is required")
    @Positive(message = "Odometer should be above 0")
    @Column
    private Double odometer;

    @NotNull(message = "Sale Price is required")
    @Positive(message = "Sale Price should be above 0")
    @Column
    private BigDecimal salePrice;

    @NotNull(message = "Whether sold is required")
    @Column(name = "Sold")
    private Boolean isSold;
}
