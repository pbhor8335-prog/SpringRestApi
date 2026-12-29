package com.student.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Studentdto {
	
	@NotBlank(message = "NAme is required")
	@Size(min = 5, max = 15)
	private String name;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Enter valid email")
    private String email;
	@NotBlank(message ="Mobile no is required")
    private String mobileno;
	@NotBlank(message = "Gender is required")
    private String gender;
	@Valid
    private Addressdto address;

}
