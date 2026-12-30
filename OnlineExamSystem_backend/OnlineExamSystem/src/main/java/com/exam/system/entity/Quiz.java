package com.exam.system.entity;

import java.sql.Date;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "quiz")
public class Quiz {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "quiz_id")
	private Integer quizId;

	@Column(name = "quiz_name")
	private String quizName;

	@Column(name = "quiz_desc")
	private String quizDesc;

	@Column(name = "max_marks")
	private Double maxMarks;

	@Column(name = "no_of_que")
	private Integer noOfQue;

	@Column(name = "active")
	private Boolean active = false;

	@Column(name = "start_time", columnDefinition = "TIMESTAMP")
	private Timestamp startTime; // datetime

	@Column(name = "end_time", columnDefinition = "TIMESTAMP") // columnDefinition = "TIMESTAMP"
	private Timestamp endTime;

	@Column(name = "create_time", columnDefinition = "TIMESTAMP")
	@CreationTimestamp
	private Timestamp createTime;

	@Column(name = "updated_time", columnDefinition = "TIMESTAMP")
	@UpdateTimestamp
	private Timestamp updatedTime;

	@Column(name = "pssing_marks")
	private Integer passingMarks;

	// fk
	// sub_id
	@ManyToOne
	private Subject subject;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	public Quiz() {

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

//	public String getCreateTimeFormatted() {
//        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        return formatter.format(createTime);
//    }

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

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

//	public List<Question> getQuestion() {
//		return question;
//	}
//
//	public void setQuestion(List<Question> question) {
//		this.question = question;
//	}
//
//	public List<StudentQuiz> getStudentQuiz() {
//		return studentQuiz;
//	}
//
//	public void setStudentQuiz(List<StudentQuiz> studentQuiz) {
//		this.studentQuiz = studentQuiz;
//	}
//
//	public List<Result> getResult() {
//		return result;
//	}
//
//	public void setResult(List<Result> result) {
//		this.result = result;
//	}

}
