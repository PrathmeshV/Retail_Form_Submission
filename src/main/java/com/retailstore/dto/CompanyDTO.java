package com.retailstore.dto;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Data
public class CompanyDTO {
    private String id;

    @NotBlank(message = "Company name is required")
    private String companyName;

    private String gstNumber;

    @NotBlank(message = "Address is required")
    private String address;

    private String contactPerson;

    @Pattern(regexp = "^$|^[0-9]{7,15}$", message = "Contact number must be 7-15 digits")
    private String contactNumber;

    @Email(message = "Invalid email")
    private String email;
}
