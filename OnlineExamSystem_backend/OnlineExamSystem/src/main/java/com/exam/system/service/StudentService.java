package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.exam.system.dao.ChangePassword;
import com.exam.system.dao.StudentDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Student;

public interface StudentService {
	//create
	public ResponseEntity<String> addStudent(StudentDao studentDao) throws Exception;
	
	//update
	public StudentDao updateStudent(Integer studentId, StudentDao studentDao) throws Exception;
	
	//get all
	public List<StudentDao> getAllStudent();
	
	//get
	public StudentDao getStudent(Integer studentId) throws Exception;
	
	//delete
	public StudentDao deleteStudent(Integer studentId);
	
	//delete by department
	public List<Student> deleteByDepartmentId(Integer departmentId) throws Exception;
	
	//delete by yearId
	public List<StudentDao> deleteByYearId(Integer yearId);
	
	//change password
	public ResponseEntity<String> changePassword(ChangePassword changePassword) throws Exception;
	
	//forgott password
	public ResponseEntity<String> forgottPassword(String username);
	
	//count student
	public Integer countActiveStudent();
	
	//find by department
//	public Student findByDepartmentId(Integer departmentId);
	
	
}
