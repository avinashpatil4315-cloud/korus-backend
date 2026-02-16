package com.korus.ems.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeDTO {

    private Long empID;

    @NotBlank(message = "First name is required")
    private String name;

    @NotBlank(message = "Last name is required")
    private String lname;

    @NotBlank(message = "Date of birth is required")
    private String dob;

    @NotBlank(message = "Salary is required")
    private String salary;

    @NotBlank(message = "Address is required")
    private String address;

    @Pattern(regexp = "\\d{12}", message = "Aadhar must be 12 digits")
    private String aadhar;

    @Pattern(regexp = "\\d{10}", message = "Phone must be 10 digits")
    private String phone;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Education is required")
    private String education;

    @NotBlank(message = "Designation is required")
    private String designation;
}