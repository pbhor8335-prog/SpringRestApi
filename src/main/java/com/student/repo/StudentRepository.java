package com.student.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.dto.Studentdto;
import com.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

	boolean existsByEmail(String email);
	
	Student findByName(String name);
	
	Student findByEmail(String email);
	
	Student findByMobileno(String mobileno);
	
	List<Student> findByGender(String gender);
	
	List<Student> findByAddressCity(String city);
	
	List<Student> findByAddressDistrict(String district);
	
	List<Student> findByAddressState(String state);
	
	List<Student> findByAddressCountry(String country);
	
	List<Student> findByAddressPincode(String pincode);
	
	List<Student> findByAddressArea(String area);
	
	List<Student> findByAddressStreet(String street);
}
