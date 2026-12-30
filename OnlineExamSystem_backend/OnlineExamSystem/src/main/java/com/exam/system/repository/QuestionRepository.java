package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

	@Query(value = "SELECT q FROM Question q "
			+ "WHERE q.isDeleted = false AND q.quiz.quizId = :quizId ORDER BY q.updatedTime DESC")
	List<Question> findByQuizId(Integer quizId);
}
