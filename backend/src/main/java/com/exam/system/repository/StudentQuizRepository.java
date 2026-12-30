package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.StudentQuiz;

@Repository
public interface StudentQuizRepository extends JpaRepository<StudentQuiz, Integer> {

	@Query(value = "SELECT sq FROM StudentQuiz sq "
			+ "WHERE sq.student.studentId = :studentId AND sq.quiz.quizId = :quizId")
	public StudentQuiz findByStdentIdAndQuizId(Integer studentId, Integer quizId);

	@Query(value = "SELECT sq FROM StudentQuiz sq " + "WHERE sq.quiz.quizId = :quizId ORDER BY sq.quizEndtime DESC")
	public List<StudentQuiz> findByQuizId(Integer quizId);

	@Query(value = "SELECT sq FROM StudentQuiz sq "
			+ "WHERE sq.student.studentId = :studentId AND sq.isDeleted = false ORDER BY sq.quizEndtime DESC")
	public List<StudentQuiz> findByStudentId(Integer studentId);
}
