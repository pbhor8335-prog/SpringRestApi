package com.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Addressdto {
	
	@NotBlank(message = "house no Is required")
	private String houseNo;
	@NotBlank(message = "street is required")
    private String street;
	@NotBlank(message = "area is required")

    private String area;
	@NotBlank(message = "city is required")

    private String city;
	@NotBlank(message = "district is required")

    private String district;
	@NotBlank(message = "state is required")

    private String state;
	@NotBlank(message = "country is required")

    private String country;
	@NotBlank(message = "pincode is required")

    private String pincode;
    
    

}
