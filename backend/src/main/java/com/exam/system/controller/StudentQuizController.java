package com.exam.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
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

import com.exam.system.dao.StudentQuizDao;
import com.exam.system.entity.StudentQuiz;
import com.exam.system.service.impl.StudentQuizServiceImpl;

@RestController
@RequestMapping("/student_quiz")
@CrossOrigin("*")
public class StudentQuizController {
	
	@Autowired
	private StudentQuizServiceImpl studentQuizService;

	@PostMapping("/")
	public StudentQuizDao addStudentQuiz(@RequestBody StudentQuizDao studentQuizDao ){
		
		return studentQuizService.addStudentQuiz(studentQuizDao);
	}
	
	@PutMapping("/{studentQuizId}")
	public StudentQuiz updateStudentQuiz(@PathVariable("studentQuizId") Integer studentQuizId, @RequestBody StudentQuizDao studentQuizDao) {
		StudentQuiz studentQuiz = new StudentQuiz();
		return studentQuiz;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllStudentQuiz(){
		StudentQuiz studentQuiz =  new StudentQuiz();
		return ResponseEntity.ok("get all studentQuiz");
	}
	
	//get by student and quiz Id
	@GetMapping("/{studentId}/{quizId}")
	public StudentQuizDao getStudentQuizByStuIdAndQuizId(@PathVariable("studentId") Integer studentId, @PathVariable("quizId") Integer quizId) {
		
		return this.studentQuizService.getStudentQuizByStuIdAndQuizId(studentId,quizId);		
	}
	
	//get by quiz Id
	@GetMapping("/{quizId}")
	public List<StudentQuizDao> getStudentQuizListbyQuizId(@PathVariable("quizId") Integer quizId){
		return this.studentQuizService.getStudentQuizByQuizId(quizId);
	}
	
	@DeleteMapping("/{studentQuizId}")
	public ResponseEntity<?> deleteStudenQuiz(@PathVariable("studentQuizId") Integer studentQuizId){
		return ResponseEntity.ok("deleted");
	}
	
	@GetMapping("/attempted/{studentId}/{quizId}")
	public ResponseEntity<String> getAttemptedQuizOrNot(@PathVariable("studentId") Integer studentId, @PathVariable("quizId") Integer quizId){
		return this.studentQuizService.getQuizAttemptedOrNot(studentId, quizId);
	}
	
	//get by student id
	@GetMapping("/attempted/{studentId}")
	public List<StudentQuizDao> getAttemptedByStudentId(@PathVariable("studentId") Integer studentId){
		return this.studentQuizService.getStudentQuizByStudentId(studentId);
	}
	
	//download csv file
	@GetMapping("/download/{quizId}")
	public ResponseEntity<Resource> getFile(@PathVariable("quizId") Integer quizId) {
	    String filename = "tutorials.csv";
	    InputStreamResource file = new InputStreamResource(studentQuizService.load(quizId));

	    return ResponseEntity.ok()
	        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
	        .contentType(MediaType.parseMediaType("application/csv"))
	        .body(file);
	  }
}
