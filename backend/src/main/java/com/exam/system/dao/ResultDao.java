package com.exam.system.dao;


public class ResultDao {

    private Integer resultId;
	private Double obtainMarks;
	private String resultStatus;
	private StudentDao student;
	private QuizDao quiz;
	private Boolean isDeleted = false;
	
	public ResultDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getResultId() {
		return resultId;
	}
	public void setResultId(Integer resultId) {
		this.resultId = resultId;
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
	
	
	
}
