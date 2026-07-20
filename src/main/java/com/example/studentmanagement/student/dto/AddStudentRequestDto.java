package com.example.studentmanagement.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentRequestDto {
    @NotBlank(message = "name is required")
    @Size(min = 3 ,max = 50,message = "name should be greater that 3 and less than 50")
    private String name;


    @Email
    @NotBlank(message = "Email is required")
    private String email;
}
