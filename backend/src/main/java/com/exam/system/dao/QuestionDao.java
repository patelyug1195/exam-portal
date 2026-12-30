package com.exam.system.dao;

import java.util.List;

public class QuestionDao {


	private Integer QuestionId;
	private String queContent;
	private Double QuestionMarks;
	private QuizDao quiz;
	private Boolean isDeleted = false;
	private List<AnswerDao> answer;
	
	public QuestionDao() {
		super();
		
	}
	
	public Integer getQuestionId() {
		return QuestionId;
	}
	public void setQuestionId(Integer questionId) {
		QuestionId = questionId;
	}
	public String getQueContent() {
		return queContent;
	}
	public void setQueContent(String queContent) {
		this.queContent = queContent;
	}
	public Double getQuestionMarks() {
		return QuestionMarks;
	}
	public void setQuestionMarks(Double questionMarks) {
		QuestionMarks = questionMarks;
	}
	public QuizDao getQuiz() {
		return quiz;
	}
	public void setQuiz(QuizDao quiz) {
		this.quiz = quiz;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public List<AnswerDao> getAnswer() {
		return answer;
	}

	public void setAnswer(List<AnswerDao> answer) {
		this.answer = answer;
	}
	
	
}
