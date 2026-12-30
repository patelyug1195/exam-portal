package com.exam.system.entity;

import java.sql.Timestamp;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "question")
public class Question {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "question_id")
	private Integer QuestionId;

	@Column(name = "que_content")
	private String queContent;

	@Column(name = "question_marks")
	private Double QuestionMarks;

	// fk
	// quiz_id
	@ManyToOne
	private Quiz quiz;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	@Column(name = "create_time", columnDefinition = "TIMESTAMP")
	@CreationTimestamp
	private Timestamp createTime;

	@Column(name = "updated_time", columnDefinition = "TIMESTAMP")
	@UpdateTimestamp
	private Timestamp updatedTime;

	public Question() {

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

	public Quiz getQuiz() {
		return quiz;
	}

	public void setQuiz(Quiz quiz) {
		this.quiz = quiz;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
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

}
