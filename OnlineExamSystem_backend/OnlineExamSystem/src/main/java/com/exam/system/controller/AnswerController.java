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

import com.exam.system.dao.AnswerDao;
import com.exam.system.entity.Answer;
import com.exam.system.repository.AnswerRepository;

@RestController
@RequestMapping("/answer")
@CrossOrigin("*")
public class AnswerController {
	
	@Autowired
	private AnswerRepository answerRepository;

	@PostMapping("/")
	public ResponseEntity<?> addAnswer(@RequestBody AnswerDao answerDao){
		
		Answer answer = new Answer();
		return ResponseEntity.ok("add answer");
	}
	
	@PutMapping("/{answerId}")
	public Answer updateAnswer(@PathVariable("answerId") Integer answerId, @RequestBody AnswerDao answerDao) {
		
		Answer answer = new Answer();
		return answer;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllAnswer(){
		Answer answer = new Answer();
		return ResponseEntity.ok("get all Answer");
	}
	
	@GetMapping("/{answerId}")
	public Answer getAnswerById(@PathVariable("answerId") Integer answerId) {
		
		Answer answer = this.answerRepository.findById(answerId).get();
		return answer;
	}
	
	@DeleteMapping("/{answerId}")
	public ResponseEntity<?> deleteAnswer(@PathVariable("answerId") Integer answerId){
		
		Answer answer = new Answer();
		return ResponseEntity.ok("answer deleted");
	}

}
