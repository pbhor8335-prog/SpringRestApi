package com.student.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.student.dto.Addressdto;
import com.student.dto.Studentdto;
import com.student.entity.Address;
import com.student.entity.Student;
import com.student.exception.DuplicateEmailValidException;
import com.student.exception.StudentNotFoundException;
import com.student.repo.StudentRepository;
import com.student.service.StudentService;

import ch.qos.logback.core.joran.util.beans.BeanUtil;

@Service
public class StudentServiceImpl implements StudentService{

	StudentRepository repository;
	public StudentServiceImpl(StudentRepository repository) {
		this.repository=repository;
		// TODO Auto-generated constructor stub
	}
	@Override
	public Studentdto saveStudent(Studentdto studentdto) {
		// TODO Auto-generated method stub
		if(repository.existsByEmail(studentdto.getEmail()))
		{
			throw new DuplicateEmailValidException("Duplication Email :"+studentdto.getEmail());
		}
		Student student=new Student();
		student.setName(studentdto.getName());
		student.setEmail(studentdto.getEmail());
		student.setMobileno(studentdto.getMobileno());
		student.setGender(studentdto.getGender());
		
		Address address=new Address();
		
		address.setArea(studentdto.getAddress().getArea());
		address.setCity(studentdto.getAddress().getCity());
		address.setCountry(studentdto.getAddress().getCountry());
		address.setDistrict(studentdto.getAddress().getDistrict());
		address.setHouseNo(studentdto.getAddress().getHouseNo());
		address.setState(studentdto.getAddress().getState());
		address.setStreet(studentdto.getAddress().getStreet());
		address.setPincode(studentdto.getAddress().getPincode());
		
		student.setAddress(address);
		
		address.setStudent(student);
		Student savedstudent = repository.save(student);
		
		return studentdto;
	}
	@Override
	public List<Studentdto> saveallStudent(List<Studentdto> studentdto) {
		// TODO Auto-generated method stub
		
//		repository.saveAll(dto);
		
		List<Student> students=new ArrayList<Student>();
		
		for(Studentdto dto:studentdto)
		{
			Student student=new Student();
			student.setEmail(dto.getEmail());
			student.setGender(dto.getGender());
			student.setMobileno(dto.getMobileno());
			student.setName(dto.getName());
			
			
			Address address=new Address();
			
			address.setArea(dto.getAddress().getArea());
			address.setCity(dto.getAddress().getCity());
			address.setCountry(dto.getAddress().getCountry());
			address.setDistrict(dto.getAddress().getDistrict());
			address.setHouseNo(dto.getAddress().getHouseNo());
			address.setPincode(dto.getAddress().getPincode());
			address.setState(dto.getAddress().getState());
			address.setStreet(dto.getAddress().getStreet());
			
			student.setAddress(address);
			address.setStudent(student);
			
			students.add(student);
		}
		
		List<Student> saveAll = repository.saveAll(students);
		return studentdto;
	}
	@Override
	public Studentdto getByStudentId(Integer id) {
		// TODO Auto-generated method stub
		
		Optional<Student> op = repository.findById(id);
		if(op.isPresent())
		{
			Student student = op.get();
			
			Studentdto dto=new Studentdto();
			BeanUtils.copyProperties(student, dto);
			
		    Addressdto addressdto=new Addressdto();
		    BeanUtils.copyProperties(student.getAddress(), addressdto);
		    
		    dto.setAddress(addressdto);
		    
		    
		    return dto;
		}
		throw new StudentNotFoundException("StudentNotFoundWith id :"+id);
	}
	@Override
	public List<Studentdto> getAllStudent() {
		// TODO Auto-generated method stub
		
		 List<Student> students = repository.findAll();

		    List<Studentdto> dtos = new ArrayList<>();

		    for (Student student : students) {

		        Studentdto dto = new Studentdto();
		        BeanUtils.copyProperties(student, dto, "address");

		        Addressdto addressdto = new Addressdto();

		        BeanUtils.copyProperties(student.getAddress(), addressdto, "houseno", "student");

		        addressdto.setHouseNo(student.getAddress().getHouseNo());

		        dto.setAddress(addressdto);

		        dtos.add(dto);
	}
		    return dtos;
	}
	@Override
	public Studentdto getByName(String name) {
		// TODO Auto-generated method stub
		
		Student student = repository.findByName(name);
		
		if(student==null)
		{
			throw new StudentNotFoundException("Student not Found With Name :"+name);
			
		}
		
		Studentdto dto=new Studentdto();
		BeanUtils.copyProperties(student, dto,"address");
		
		Addressdto dto1=new Addressdto();
		
		BeanUtils.copyProperties(student.getAddress(), dto1,"student");
		
//		student.setAddress(null);
		dto.setAddress(dto1);
		return dto;
	}
	@Override
	public Studentdto getbyemail(String email) {
		
		Student student = repository.findByEmail(email);
		
		if(student==null)
		{
			throw new StudentNotFoundException("Student not found With email :"+email);
		}
		
		Studentdto dto=new Studentdto();
		
		BeanUtils.copyProperties(student, dto,"address");
		
		Addressdto addressdto=new Addressdto();
		
		BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
		
		
		dto.setAddress(addressdto);
		// TODO Auto-generated method stub
		return dto;
	}
	@Override
	public Studentdto getByMobileno(String mobileno) {
		// TODO Auto-generated method stub
		
		Student student = repository.findByMobileno(mobileno);
		if(student==null)
		{
			throw new StudentNotFoundException("Student not Found With Number :"+mobileno);
		}
		
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
					
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
		
		return dto;
	}
	@Override
	public List<Studentdto> getByGender(String gender) {
		// TODO Auto-generated method stub
		
		  List<Student> students = repository.findByGender(gender);
		  
		  List<Studentdto> dtos=new ArrayList<Studentdto>();
		  for(Student student:students)
		  {
			  Studentdto dto=new Studentdto();
			  
			  BeanUtils.copyProperties(student, dto,"address");
			  
			  Addressdto addressdto =new Addressdto();
			  
			  BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			  
			  dto.setAddress(addressdto);
			  
			  dtos.add(dto);
		  }
		return dtos;
	}
	@Override
	public List<Studentdto> getByAddressCity(String city) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressCity(city);
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found With City :"+city);
		}
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"address");
			
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
			
		}
		return dtos;
	}
	@Override
	public List<Studentdto> getByAddressDistrict(String district) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressDistrict(district);
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found in District :"+district);
		}
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
		}
		return dtos;
	}
	@Override
	public List<Studentdto> getByAddressState(String state) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressState(state);
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found in state :"+state);
			
		}
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
			
			
		}
		return dtos;
	}
	@Override
	public List<Studentdto> getByAddressCountry(String country) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressCountry(country);
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found With "+country);
		}
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto =new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
			
		}
		return dtos;
	}
	@Override
	public List<Studentdto> getByAddressPincode(String pincode) {
		// TODO Auto-generated method stub
		List<Student> students = repository.findByAddressPincode(pincode);
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found With Pincode :"+pincode);
		}
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
		}
		
		return dtos;
	}
	
	@Override
	public List<Studentdto> getByAddressArea(String area) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressArea(area);
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not found With Area :"+area);
		}
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
		}
		return dtos;
	}
	
	@Override
	public List<Studentdto> getByAddressStreet(String street) {
		// TODO Auto-generated method stub
		
		List<Student> students = repository.findByAddressStreet(street);
		
		List<Studentdto> dtos=new ArrayList<Studentdto>();
		
		if(students.isEmpty())
		{
			throw new StudentNotFoundException("Student Not Found With Street :"+street);
		}
		
		for(Student student:students)
		{
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(student, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(student.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			dtos.add(dto);
			}
		return dtos;
	}
	
	@Override
	public Studentdto updateStudent(Integer id, Studentdto studentdto) {
		// TODO Auto-generated method stub
		
		Optional<Student> op = repository.findById(id);
		
		if(op.isPresent())
		{
			Student student = op.get();
			
			student.setName(studentdto.getName());
			student.setEmail(studentdto.getEmail());
			
			student.setGender(studentdto.getGender());
			
			student.setMobileno(studentdto.getMobileno());
			
			Address address=new Address();
			
			address.setArea(studentdto.getAddress().getArea());
			address.setCity(studentdto.getAddress().getCity());
			
			address.setCountry(studentdto.getAddress().getCountry());
			address.setDistrict(studentdto.getAddress().getDistrict());
			address.setHouseNo(studentdto.getAddress().getHouseNo());
			address.setPincode(studentdto.getAddress().getPincode());
			address.setState(studentdto.getAddress().getState());
			address.setStreet(studentdto.getAddress().getStreet());
			student.setAddress(address);
			address.setStudent(student);
			
			Student updatedStudent = repository.save(student);
			
			Studentdto dto=new Studentdto();
			
			BeanUtils.copyProperties(updatedStudent, dto,"address");
			
			Addressdto addressdto=new Addressdto();
			
			BeanUtils.copyProperties(updatedStudent.getAddress(), addressdto,"student");
			
			dto.setAddress(addressdto);
			
			
			return dto;
			
		}
		
		throw new StudentNotFoundException("Student Not Found With Id :"+id);
	}
	
	@Override
	public String deleteStudent(Integer id) {
		// TODO Auto-generated method stub
		
//		<Optional<Student>> = epository.deleteById(id);
		Optional<Student> op=repository.findById(id);
		
		if(op.isPresent())
		{
			repository.deleteById(id);
			
			return "Student Deleted With SuccessFully With Id :"+id;
		}
		
		throw new StudentNotFoundException("Student Not Found With id :"+id);
	}
	
}


