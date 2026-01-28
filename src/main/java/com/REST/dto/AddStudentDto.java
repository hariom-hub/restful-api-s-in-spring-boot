package com.REST.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AddStudentDto {
    @NotBlank(message = "name is required.")
    @Size(min = 3, max = 30, message = "name should be within the range of 3 to 30 characters.")
    private String name;
    @Email
    @NotBlank(message = "Email is required.")
    private String email;
    private int age;
    private String education;
}
