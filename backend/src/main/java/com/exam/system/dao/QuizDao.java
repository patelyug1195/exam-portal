package com.exam.system.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

public class QuizDao {

    private Integer quizId;
	private String quizName;
	private String quizDesc;
	private Double maxMarks;
	private Integer noOfQue;
	private Boolean active = false;
	private Timestamp startTime;
	private Timestamp endTime;
	private Timestamp createTime;
	private Timestamp updatedTime;
	private Integer passingMarks;
	private SubjectDao subject;
	private String year;                            //extra
	private Boolean isDeleted = false;
//	private List<QuestionDao> question;
	
	public QuizDao() {
		super();
	}
	
	
	
	
	public QuizDao(String quizName, String quizDesc, Double maxMarks, Integer noOfQue, Boolean active,
			Timestamp startTime, Timestamp endTime, Timestamp createTime, Timestamp updatedTime, Integer passingMarks,
			SubjectDao subject, Boolean isDeleted) {
		super();
		
		this.quizName = quizName;
		this.quizDesc = quizDesc;
		this.maxMarks = maxMarks;
		this.noOfQue = noOfQue;
		this.active = active;
		this.startTime = startTime;
		this.endTime = endTime;
		this.createTime = createTime;
		this.updatedTime = updatedTime;
		this.passingMarks = passingMarks;
		this.subject = subject;
		this.isDeleted = isDeleted;
	}




	public Integer getQuizId() {
		return quizId;
	}
	public void setQuizId(Integer quizId) {
		this.quizId = quizId;
	}
	public String getQuizName() {
		return quizName;
	}
	public void setQuizName(String quizName) {
		this.quizName = quizName;
	}
	public String getQuizDesc() {
		return quizDesc;
	}
	public void setQuizDesc(String quizDesc) {
		this.quizDesc = quizDesc;
	}
	public Double getMaxMarks() {
		return maxMarks;
	}
	public void setMaxMarks(Double maxMarks) {
		this.maxMarks = maxMarks;
	}
	public Integer getNoOfQue() {
		return noOfQue;
	}
	public void setNoOfQue(Integer noOfQue) {
		this.noOfQue = noOfQue;
	}
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	public Timestamp getStartTime() {
		return startTime;
	}
	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}
	public Timestamp getEndTime() {
		return endTime;
	}
	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}
	public Timestamp getCreateTime() {
		return createTime;
	}
	public void setCreateTime(Timestamp createTime) {
		this.createTime = createTime;
	}
	public Timestamp getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Timestamp updatedTime) {
		this.updatedTime = updatedTime;
	}
	public Integer getPassingMarks() {
		return passingMarks;
	}
	public void setPassingMarks(Integer passingMarks) {
		this.passingMarks = passingMarks;
	}
	public SubjectDao getSubject() {
		return subject;
	}
	public void setSubject(SubjectDao subject) {
		this.subject = subject;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

//	public List<QuestionDao> getQuestion() {
//		return question;
//	}
//
//	public void setQuestion(List<QuestionDao> question) {
//		this.question = question;
//	}
	
	
}
