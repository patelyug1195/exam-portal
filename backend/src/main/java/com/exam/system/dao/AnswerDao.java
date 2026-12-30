package com.exam.system.dao;



public class AnswerDao {

    private Integer answerId;
	private String ansContent;
	private Boolean isCorrect;
	private QuestionDao question;
	private  Boolean isDeleted = false;
	
	
	public AnswerDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getAnswerId() {
		return answerId;
	}
	public void setAnswerId(Integer answerId) {
		this.answerId = answerId;
	}
	public String getAnsContent() {
		return ansContent;
	}
	public void setAnsContent(String ansContent) {
		this.ansContent = ansContent;
	}
	public Boolean getIsCorrect() {
		return isCorrect;
	}
	public void setIsCorrect(Boolean isCorrect) {
		this.isCorrect = isCorrect;
	}
	public QuestionDao getQuestion() {
		return question;
	}
	public void setQuestion(QuestionDao question) {
		this.question = question;
	}
	
	public Boolean getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
}
