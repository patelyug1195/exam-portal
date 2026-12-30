package com.exam.system.dao;

import java.sql.Timestamp;

public class StudentQuizDao {


	private Integer studentQuizId;
	private Timestamp quizStarttime;
	private Timestamp quizEndtime;
	private Integer noOfQuestionAttempt;
	private Integer noOfAnswerCorrect;
	private Double obtainMarks;
	private String resultStatus;
	private StudentDao student;
	private QuizDao quiz;
	private Boolean isDeleted = false;
	private Integer tabSwitchCount = 0;
	
	public StudentQuizDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getStudentQuizId() {
		return studentQuizId;
	}
	public void setStudentQuizId(Integer studentQuizId) {
		this.studentQuizId = studentQuizId;
	}
	
	public Timestamp getQuizStarttime() {
		return quizStarttime;
	}
	public void setQuizStarttime(Timestamp quizStarttime) {
		this.quizStarttime = quizStarttime;
	}
	
	public Timestamp getQuizEndtime() {
		return quizEndtime;
	}
	public void setQuizEndtime(Timestamp quizEndtime) {
		this.quizEndtime = quizEndtime;
	}
	public Integer getNoOfQuestionAttempt() {
		return noOfQuestionAttempt;
	}
	public void setNoOfQuestionAttempt(Integer noOfQuestionAttempt) {
		this.noOfQuestionAttempt = noOfQuestionAttempt;
	}
	
	public Integer getNoOfAnswerCorrect() {
		return noOfAnswerCorrect;
	}
	public void setNoOfAnswerCorrect(Integer noOfAnswerCorrect) {
		this.noOfAnswerCorrect = noOfAnswerCorrect;
	}
	
	public Double getObtainMarks() {
		return obtainMarks;
	}
	public void setObtainMarks(Double obtainMarks) {
		this.obtainMarks = obtainMarks;
	}
	public String getResultStatus() {
		return resultStatus;
	}
	public void setResultStatus(String resultStatus) {
		this.resultStatus = resultStatus;
	}
	public StudentDao getStudent() {
		return student;
	}
	public void setStudent(StudentDao student) {
		this.student = student;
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
	public Integer getTabSwitchCount() {
		return tabSwitchCount;
	}
	public void setTabSwitchCount(Integer tabSwitchCount) {
		this.tabSwitchCount = tabSwitchCount;
	}
	
	
}