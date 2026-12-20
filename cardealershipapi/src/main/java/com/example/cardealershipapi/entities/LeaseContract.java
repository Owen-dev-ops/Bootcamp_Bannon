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
import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "lease_contracts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LeaseContract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leaseContractId;

    @NotNull(message = "Dealership Id is required")
    @Column
    private Integer dealershipId;

    @NotBlank(message = "Vin is required")
    @Size(min = 1, max = 17, message = "Vin should be between 1 and 17 characters")
    @Column
    private String vin;

    @NotBlank(message = "Contract Date is required")
    @Column
    private LocalDate contractDate;

    @NotBlank(message = "Customer name is required")
    @Size(min = 1, max = 50, message = "Customer Name should be between 1 and 50 characters")
    @Column
    private String customerName;

    @NotNull(message = "Total Price is required")
    @Positive(message = "Total Price should be above 0")
    @Column
    private BigDecimal totalPrice;

    @NotNull(message = "End Value is required")
    @Positive(message = "End Value should be above 0")
    @Column
    private BigDecimal endValue;

    @NotNull(message = "Lease fee is required")
    @Positive(message = "Lease fee should be above 0")
    @Column
    private BigDecimal leaseFee;

    @NotNull(message = "Monthly Payment is required")
    @Positive(message = "Monthly Payment should be above 0")
    @Column
    private BigDecimal monthlyPayment;

    @NotNull(message = "Annual Rate is required")
    @Column
    private BigDecimal annualRate;

    @NotNull(message = "Number of Months is required")
    @Positive(message = "Number of Months should be above 0")
    @Column
    private BigDecimal numMonths;
}
