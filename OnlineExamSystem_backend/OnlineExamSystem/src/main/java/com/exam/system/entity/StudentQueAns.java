package com.exam.system.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "student_que_ans")
public class StudentQueAns {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_que_ans_id")
	private Integer studentQueAnsId;

	// fk
	// student_id
	@ManyToOne
	private Student student;

	// question_id
	@ManyToOne
	private Question question;

	// answer_id
	@ManyToOne
	private Answer answer;

	@Column(name = "question_marks")
	private Double QuestionMarks;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	public StudentQueAns() {

	}

	public Integer getStudentQueAnsId() {
		return studentQueAnsId;
	}

	public void setStudentQueAnsId(Integer studentQueAnsId) {
		this.studentQueAnsId = studentQueAnsId;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Question getQuestion() {
		return question;
	}

	public void setQuestion(Question question) {
		this.question = question;
	}

	public Answer getAnswer() {
		return answer;
	}

	public void setAnswer(Answer answer) {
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

}
