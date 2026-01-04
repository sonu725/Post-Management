package com.spring.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.spring.annotation.EmplyoeeValidation;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class EmployeeDto {

    Long id;
    @NotBlank(message="Name of the Employee cannot be blank")
    @Size(min=3,max = 20, message = "Number of characters in name should be in the range: [3, 10]")
    String name;
    @Email
    @NotBlank
    String email;
    @NotNull
    @Max(value = 80, message = "Age of Employee cannot be greater than 80")
    @Min(value = 18, message = "Age of Employee cannot be less than 18")
    Integer age;
    @PastOrPresent(message = "DateOfJoining field in Employee cannot be in the future")
    LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    Boolean isActive;

    @EmplyoeeValidation(message = "Roles will be either USER or ADMIN")
    String role;

    @NotNull(message = "Salary should not be nulled")
    @Positive(message = "Salary should be a positive number")
    @DecimalMin(value = "100.50", message = "Minimum salary should be 100.50")
    @DecimalMax(value = "1000000.95" ,message = "Maximum salary should be 1000000.92")
    @Digits(integer = 7, fraction = 2, message = "The salary can be in the form XXXXX.YY")
    Double salary;
}
