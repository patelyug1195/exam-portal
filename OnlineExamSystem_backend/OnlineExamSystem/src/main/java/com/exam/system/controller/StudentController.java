package com.exam.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exam.system.dao.ChangePassword;
import com.exam.system.dao.StudentDao;
import com.exam.system.entity.Student;
import com.exam.system.service.impl.StudentServiceImpl;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class StudentController {

	@Autowired
	private StudentServiceImpl studentService;
	
	@PostMapping("/")
	public ResponseEntity<String> addStudent(@RequestBody StudentDao studentDao) throws Exception{
		
		return this.studentService.addStudent(studentDao);
	}
	
	@PutMapping("/{studentId}")
	public StudentDao updateStudent(@PathVariable("studentId") Integer studentId, @RequestBody StudentDao studentDao) throws Exception {
		
		return this.studentService.updateStudent(studentId, studentDao);
	}
	
	@GetMapping("/")
	public List<StudentDao> getAllStudent(){
		
		return studentService.getAllStudent();
	}
	
	@GetMapping("/{studentId}")
	public StudentDao getStudentById(@PathVariable("studentId") Integer studentId) throws Exception {
		
		return studentService.getStudent(studentId);
	}
	
	@DeleteMapping("/{studentId}")
	public StudentDao deleteStudent(@PathVariable("studentId") Integer studentId){
		
		return this.studentService.deleteStudent(studentId);
	}
	
	@DeleteMapping("/department/{departmentId}")
	public List<Student> deleteByDepartmentId(@PathVariable("departmentId") Integer departmentId) throws Exception {
		return this.studentService.deleteByDepartmentId(departmentId);
	}
	
	@DeleteMapping("/year/{yearId}")
	public List<StudentDao> deleteByYearId(@PathVariable("yearId") Integer yearId){
		return this.studentService.deleteByYearId(yearId);
	}
	
	@PutMapping("/change-password/{username}")
	public  ResponseEntity<String> changePassword(@PathVariable("username") String username,@RequestBody ChangePassword changePassword) throws Exception {
		return this.studentService.changePassword(changePassword);
	}
	
	@GetMapping("/count-student")
	public Integer countActiveStudent() {
		return this.studentService.countActiveStudent();
	}
	
	
}

