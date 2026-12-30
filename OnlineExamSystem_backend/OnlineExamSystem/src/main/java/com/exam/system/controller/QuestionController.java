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

import com.exam.system.dao.QuestionDao;
import com.exam.system.entity.Question;
import com.exam.system.service.impl.QuestionServiceImpl;

@RestController
@RequestMapping("/question")
@CrossOrigin("*")
public class QuestionController {

	@Autowired
	private QuestionServiceImpl questionService;
	
	@PostMapping("/")
	public QuestionDao addQuestion(@RequestBody QuestionDao questionDao){
		
		return questionService.createQuestion(questionDao);
	}
	
	@PutMapping("/{questionId}")
	public QuestionDao updateQuestion(@PathVariable("questionId") Integer questionId, @RequestBody QuestionDao questionDao) throws Exception {
		
		return this.questionService.updateQuestion(questionId, questionDao);
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllQuestion(){
		Question question = new Question();
		return ResponseEntity.ok("get all question");
	}
	
	@GetMapping("/{questionId}")
	public QuestionDao getQuestonById(@PathVariable("questionId") Integer questinId) {
		
		return this.questionService.getQuestionById(questinId);
	}
	
	// get by quiz id
	@GetMapping("/quiz/{quizId}")
	public List<QuestionDao> getQuestionByQuizId(@PathVariable("quizId") Integer quizId){
		return this.questionService.getQuestionByQuizId(quizId);
	}
	
	@DeleteMapping("/{questionId}")
	public QuestionDao deleteQuestion(@PathVariable("questionId") Integer questionId){
		
		return this.questionService.deleteQuestion(questionId);
	}
}
