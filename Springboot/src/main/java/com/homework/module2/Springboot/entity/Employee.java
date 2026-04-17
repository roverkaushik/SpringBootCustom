package com.homework.module2.Springboot.entity;

import com.homework.module2.Springboot.customannotation.ValidPassword;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.CreditCardNumber;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Employee {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    @Size(min = 3, max = 50)
    private String name;

    @Email
    private String email;

    @Positive
    private double salary;

    @Min(18)
    @Max(60)
    private int age;

    @Pattern(regexp = "\\d{10}")
    private String phone;

    @Past
    private LocalDate dob;

    @FutureOrPresent
    private LocalDate joiningDate;

    @Digits(integer = 10, fraction = 2)
    private BigDecimal bonus;

    @NotEmpty
    private String departmentName;

    @URL
    private String linkedinProfile;

    @CreditCardNumber
    private String cardNumber;

    @ValidPassword
    private String password;
}
