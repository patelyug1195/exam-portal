package com.exam.system.service;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.http.ResponseEntity;

import com.exam.system.dao.StudentQuizDao;
import com.exam.system.entity.StudentQuiz;

public interface StudentQuizService {

	//add details of student for given quiz
	public StudentQuizDao addStudentQuiz(StudentQuizDao studentQuizDao);
	
	//get details of student for  given quiz
	public StudentQuizDao getStudentQuizByStuIdAndQuizId(Integer quizId,Integer studentId);
	
	//get details of student for quiz Id
	public List<StudentQuizDao> getStudentQuizByQuizId(Integer quizId);
	
	//get details of studentQuiz using quiz id
	public List<StudentQuizDao> getStudentQuizByStudentId(Integer StudentId);
	
	//check student attempt the quiz or note
	public ResponseEntity<String> getQuizAttemptedOrNot(Integer studentId, Integer quizId);
	
	//download csv file
	public ByteArrayInputStream  load(Integer quizId);
}
