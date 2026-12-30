package com.exam.system.dao;



public class StudentQueAnsDao {


	private Integer studentQueAnsId;
	private StudentDao student;
	private QuestionDao question;
	private AnswerDao answer;
	private Double QuestionMarks;
	private Boolean isDeleted = false;
	
	public StudentQueAnsDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getStudentQueAnsId() {
		return studentQueAnsId;
	}
	public void setStudentQueAnsId(Integer studentQueAnsId) {
		this.studentQueAnsId = studentQueAnsId;
	}
	public StudentDao getStudent() {
		return student;
	}
	public void setStudent(StudentDao student) {
		this.student = student;
	}
	public QuestionDao getQuestion() {
		return question;
	}
	public void setQuestion(QuestionDao question) {
		this.question = question;
	}
	public AnswerDao getAnswer() {
		return answer;
	}
	public void setAnswer(AnswerDao answer) {
		this.answer = answer;
	}
	
	public Double getQuestionMarks() {
		return QuestionMarks;
	}
	public void setQuestionMarks(Double questionMarks) {
		QuestionMarks = questionMarks;
	}
	public Boolean getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	@Override
	public String toString() {
		return "StudentQueAnsDao [studentQueAnsId=" + studentQueAnsId + ", student=" + student + ", question="
				+ question + ", answer=" + answer + ", QuestionMarks=" + QuestionMarks + ", isDeleted=" + isDeleted
				+ "]";
	}
	
	
	
}
