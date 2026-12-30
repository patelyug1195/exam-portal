package com.exam.system.entity;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "student_quiz")
public class StudentQuiz {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_quiz_id")
	private Integer studentQuizId;

	@Column(name = "quiz_start_time", columnDefinition = "TIMESTAMP")
	private Timestamp quizStarttime;

	@Column(name = "quiz_end_time", columnDefinition = "TIMESTAMP")
	private Timestamp quizEndtime;

	@Column(name = "no_of_question_attempt")
	private Integer noOfQuestionAttempt;

	@Column(name = "no_of_answer_correct")
	private Integer noOfAnswerCorrect; // answer

	@Column(name = "obtain_marks")
	private Double obtainMarks;

	@Column(name = "result_status")
	private String resultStatus;

	// fk
//	student_id
	@ManyToOne
	private Student student;

//	quiz_id
	@ManyToOne
	private Quiz quiz;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	@Column(name = "tab_switch_count")
	private Integer tabSwitchCount = 0;

	public StudentQuiz() {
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

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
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

	public Integer getTabSwitchCount() {
		return tabSwitchCount;
	}

	public void setTabSwitchCount(Integer tabSwitchCount) {
		this.tabSwitchCount = tabSwitchCount;
	}

}