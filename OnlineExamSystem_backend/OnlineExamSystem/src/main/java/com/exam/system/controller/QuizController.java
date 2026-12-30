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

import com.exam.system.dao.QuizDao;
import com.exam.system.entity.Quiz;
import com.exam.system.service.impl.QuizServiceImpl;

@RestController
@RequestMapping("/quiz")
@CrossOrigin("*")
public class QuizController {

	@Autowired
	private QuizServiceImpl quizService;

	// create
	@PostMapping("/")
	public ResponseEntity<String> addQuiz(@RequestBody QuizDao quizDao) {

		return this.quizService.addQuiz(quizDao);
	}

	// update
	@PutMapping("/{quizId}")
	public ResponseEntity<String> updateQuiz(@PathVariable("quizId") Integer quizId, @RequestBody QuizDao quizDao)
			throws Exception {

		return this.quizService.updateQuiz(quizId, quizDao);
	}

	// get quiz
	@GetMapping("/")
	public List<QuizDao> getAllQuiz() {

		return this.quizService.getAllQuiz();
	}

	// get quiz by Id
	@GetMapping("/{quizId}")
	public QuizDao getQuizById(@PathVariable("quizId") Integer quizId) throws Exception {

		return this.quizService.getQuiz(quizId);
	}

	// delete by Id
	@DeleteMapping("/{quizId}")
	public QuizDao deleteQuiz(@PathVariable("quizId") Integer quizId) throws Exception {

		return this.quizService.deleteQuiz(quizId);
	}

	// get quiz by subjectId
	@GetMapping("subject/{subjectId}")
	public List<QuizDao> getQuizBySubjectId(@PathVariable("subjectId") Integer subjectId) {

		return this.quizService.getQuizBySubjectId(subjectId);
	}

	// get quiz by subjectId and active status
	@GetMapping("subject/active/{subjectId}")
	public List<QuizDao> getQuizBySubjectIdAndActive(@PathVariable("subjectId") Integer subjectId) {
		return this.quizService.getQuizBySubjectIdAndActive(subjectId);
	}

	// get quiz by yearId student side view
	@GetMapping("year/{yearId}")
	public List<QuizDao> getQuizByYearId(@PathVariable("yearId") Integer yearId) {
		return this.quizService.getQuizByYearId(yearId);

	}

	// get between 15 days
	@GetMapping("/quizlist")
	public List<QuizDao> getDetweenDate() {
		return this.quizService.getDateWise();
	}

	// count quiz
	@GetMapping("/count-quiz")
	public Integer countQuiz() {
		return this.quizService.countQuiz();
	}
}
