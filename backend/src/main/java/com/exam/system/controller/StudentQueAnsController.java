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
import org.springframework.web.bind.annotation.RestController;

import com.exam.system.dao.StudentQueAnsDao;
import com.exam.system.entity.StudentQueAns;
import com.exam.system.service.impl.StudentQueAnsServiceImpl;
import com.exam.system.service.impl.StudentServiceImpl;

@RestController
@RequestMapping("/student_que_ans")
@CrossOrigin("*")
public class StudentQueAnsController {

	@Autowired
	private StudentQueAnsServiceImpl studentQueAnsService;
	
	@PostMapping("/")
	public List<StudentQueAnsDao> addStudentQueAns(@RequestBody List<StudentQueAnsDao> studentQueAnsDaoList){
		
		return this.studentQueAnsService.addStudentQueAns(studentQueAnsDaoList);
	}
	
	@PutMapping("/{studentQueAnsId}")
	public StudentQueAns updatestudentQueAns(@PathVariable("studentQueAnsId") Integer studentQueAnsId,@RequestBody StudentQueAnsDao studentQueAnsDao) {
		
		StudentQueAns studentQueAns = new StudentQueAns();
		return studentQueAns;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllStudentQueAns(){
		StudentQueAns studentQueAns = new StudentQueAns();
		return ResponseEntity.ok("get all Student Question ans");
	}
	
	@GetMapping("/{studentQueAnsId}")
	public StudentQueAns getStudentQueAnsById(@PathVariable("studentQueAnsId") Integer studentQueAnsId) {
		StudentQueAns studentQueAns = new StudentQueAns();
		return studentQueAns;
	}
	
	@DeleteMapping("/{studentQueAnsId}")
	public ResponseEntity<?> deleteStudentQueAns(@PathVariable("studentQueAnsId") Integer studentQueAnsId){
		StudentQueAns studentQueAns = new StudentQueAns();
		return ResponseEntity.ok("deleted");
	}
	
}
