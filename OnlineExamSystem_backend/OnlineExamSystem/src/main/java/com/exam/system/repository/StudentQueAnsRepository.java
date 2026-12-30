package com.exam.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.StudentQueAns;

@Repository
public interface StudentQueAnsRepository extends JpaRepository<StudentQueAns, Integer> {

	@Query("SELECT SUM(s.QuestionMarks) FROM StudentQueAns s "
			+ "WHERE s.student.studentId =:studentId AND s.question.quiz.quizId = :quizId")
	public Double getObtainMarks(Integer studentId, Integer quizId);
}
