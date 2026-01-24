package com.REST.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AddStudentDto {
    private String name;
    private String email;
    private int age;
    private String education;
}
