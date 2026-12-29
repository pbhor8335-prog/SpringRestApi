package com.student.service;


import java.util.List;

import com.student.dto.Studentdto;
import com.student.entity.Student;

public interface StudentService {
	
	Studentdto saveStudent(Studentdto studentdto);
	
	List<Studentdto>saveallStudent(List<Studentdto> dto);
	
	Studentdto getByStudentId(Integer id);
	
	List<Studentdto> getAllStudent();
	
	Studentdto getByName(String name);
	
	Studentdto getbyemail(String email);
	
	Studentdto getByMobileno(String mobileno);
	
	List<Studentdto> getByGender(String gender);
	
	List<Studentdto> getByAddressCity(String city);
	
	List<Studentdto> getByAddressDistrict(String district);
	
	List<Studentdto> getByAddressState(String state);
	
	List<Studentdto> getByAddressCountry(String country);
	
	List<Studentdto> getByAddressPincode(String pincode);
	
	List<Studentdto> getByAddressArea(String area);
	
	List<Studentdto> getByAddressStreet(String street);
	
	Studentdto updateStudent(Integer id,Studentdto studentdto);
	
	String deleteStudent(Integer id);

}
