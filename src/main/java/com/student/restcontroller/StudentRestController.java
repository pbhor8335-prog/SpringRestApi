package com.student.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.dto.Studentdto;
import com.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
public  class StudentRestController {
	
	StudentService service;
	
	public StudentRestController(StudentService service) {
		// TODO Auto-generated constructor stub
		
		this.service=service;
	}
	@PostMapping("/saveStudent")
	public ResponseEntity<Studentdto> saveStudent(@Valid @RequestBody Studentdto dto)
	{
		Studentdto saveStudent = service.saveStudent(dto);
		
		
		return new ResponseEntity<Studentdto>(saveStudent,HttpStatus.CREATED);
	}
	
	@PostMapping("/saveall")
	public ResponseEntity<List<Studentdto>> saveAllStudent(@Valid @RequestBody List<Studentdto> dto)
	{
		List<Studentdto> saveallStudent = service.saveallStudent(dto);
		
		return new ResponseEntity<List<Studentdto>>(saveallStudent,HttpStatus.OK);
	}
	
	@GetMapping("/byid/{id}")
	public ResponseEntity<Studentdto> getByStudentId(@PathVariable Integer id)
	{
		Studentdto byStudentId = service.getByStudentId(id);
		
		return new ResponseEntity<Studentdto>(byStudentId,HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Studentdto>> getAllStudent()
	{
		List<Studentdto> allStudent = service.getAllStudent();
		
		return new ResponseEntity<List<Studentdto>>(allStudent,HttpStatus.OK);
	}
	
	@GetMapping("/byname/{name}")
	public ResponseEntity<Studentdto> getByName(@PathVariable String name) {
		
		Studentdto byName = service.getByName(name);
		
		return new ResponseEntity<Studentdto>(byName,HttpStatus.OK);
	}
	
	@GetMapping("/byemail/{email}")
	public ResponseEntity<Studentdto> getByEmail(@PathVariable String email)
	{
		Studentdto byemail = service.getbyemail(email);
		
		return new ResponseEntity<Studentdto>(byemail,HttpStatus.OK);
	}
	
	@GetMapping("/bymobileno/{mobileno}")
	public ResponseEntity<Studentdto> getByMobileNo(@PathVariable String mobileno)
	{
		Studentdto byMobileno = service.getByMobileno(mobileno);
		
		return new ResponseEntity<Studentdto>(byMobileno,HttpStatus.OK);
	}
	
	@GetMapping("/bygender/{gender}")
	public ResponseEntity<List<Studentdto>> getByGender(@PathVariable String gender)
	{
		List<Studentdto> byGender = service.getByGender(gender);
		
		return new ResponseEntity<List<Studentdto>>(byGender,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/{city}")
	public ResponseEntity<List<Studentdto>> getByCity(@PathVariable String city)
	{
		List<Studentdto> byAddressCity = service.getByAddressCity(city);
		
		return new ResponseEntity<List<Studentdto>>(byAddressCity,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/district/{district}")
	public ResponseEntity<List<Studentdto>> getByAddressDistrict(@PathVariable("district") String district)
	{
		List<Studentdto> byAddressDistrict = service.getByAddressDistrict(district);
		
		return new ResponseEntity<List<Studentdto>>(byAddressDistrict,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/state/{state}")
	public ResponseEntity<List<Studentdto>> getByAddressState(@PathVariable("state") String state)
	{
		List<Studentdto> byAddressState = service.getByAddressState(state);
		
		return new ResponseEntity<List<Studentdto>>(byAddressState,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/country/{country}")
	public ResponseEntity<List<Studentdto>> getByAddressCountry(@PathVariable("country") String country)
	{
		List<Studentdto> byAddressCountry = service.getByAddressCountry(country);
		
		return new ResponseEntity<List<Studentdto>>(byAddressCountry,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/pincode/{pincode}")
	public ResponseEntity<List<Studentdto>> getByAddressPincode(@PathVariable("pincode") String pincode)
	{
		List<Studentdto> byAddressPincode = service.getByAddressPincode(pincode);
		
		return new ResponseEntity<List<Studentdto>>(byAddressPincode,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/area/{area}")
	public ResponseEntity<List<Studentdto>> getByAddressArea(@PathVariable("area") String area)
	{
		List<Studentdto> byAddressArea = service.getByAddressArea(area);
		
		return new ResponseEntity<List<Studentdto>>(byAddressArea,HttpStatus.OK);
	}
	
	@GetMapping("/byAddress/street/{street}")
	public ResponseEntity<List<Studentdto>> getByAddressStreet(@PathVariable("street") String street)
	{
		List<Studentdto> byAddressStreet = service.getByAddressStreet(street);
		
		return new ResponseEntity<List<Studentdto>>(byAddressStreet,HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Studentdto> updatedStudent(@PathVariable Integer id, @RequestBody Studentdto studentdto)
	{
		Studentdto updateStudent = service.updateStudent(id, studentdto);
		
		return new ResponseEntity<Studentdto>(updateStudent,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable Integer id)
	{
		String deleteStudent = service.deleteStudent(id);
		
		return new ResponseEntity<String>(deleteStudent,HttpStatus.OK);
	}

}
