package com.exam.system.service;

import java.util.List;

import com.exam.system.dao.AnswerDao;
import com.exam.system.dao.QuestionDao;
import com.exam.system.entity.Question;

public interface QuestionService {

	//create question
	public QuestionDao createQuestion(QuestionDao questionDao);
	
	//update 
	public QuestionDao updateQuestion(Integer questionId,QuestionDao questionDao) throws Exception;
	
	//get all answer
	public List<QuestionDao> getAllQuestion();
	
	//get by Id
	public QuestionDao getQuestionById(Integer questionId);
	
	//get by quiz Id
	public List<QuestionDao> getQuestionByQuizId(Integer quizId);
	
	//delete by id
	public QuestionDao deleteQuestion(Integer questionId);
	
	//delete by questionId
	public List<QuestionDao> deleteQuestionByQuizId(Integer quizId) throws Exception;
	
	
}
