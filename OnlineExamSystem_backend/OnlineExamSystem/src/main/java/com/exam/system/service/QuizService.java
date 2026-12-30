package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.exam.system.dao.QuizDao;
import com.exam.system.entity.Quiz;


public interface QuizService {

	//create
	public ResponseEntity<String> addQuiz(QuizDao quizDao);
	
	//update
	public ResponseEntity<String> updateQuiz(Integer quizId, QuizDao quizDao) throws Exception;
	
	//get all
	public List<QuizDao> getAllQuiz();
	
	//get
	public QuizDao getQuiz(Integer quizId) throws Exception;
	
	//delete
	public QuizDao deleteQuiz(Integer quizId) throws Exception;
	
	//get Quiz By SubjectId
	public List<QuizDao> getQuizBySubjectId(Integer subjectId);
	
	//delete quiz by 
	public List<QuizDao> deleteQuizBySubjectId(Integer subjectId) throws Exception;
	
	//get quiz by yearId
	public List<QuizDao> getQuizByYearId(Integer yearId);
	
	//get by subject id and Active status
	public List<QuizDao> getQuizBySubjectIdAndActive(Integer subjectId);
	
	//delete quiz by department id
	public List<QuizDao> deleteQuizByDeprtmentId(Integer departmentId) throws Exception;
	
	// delete quiz by year id
	public List<QuizDao> deleteQuizByYearId(Integer yearId) throws Exception;
	
	//get next 15 day
	public List<QuizDao> getDateWise();
	
	//count quiz
	public Integer countQuiz();
}
