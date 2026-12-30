package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Answer;
import com.exam.system.entity.Question;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Integer> {

//	@Query(value = "SELECT a FROM Answer a " + " WHERE a.isDeleted=false AND a.question.questionId = :questionId")
//	public List<Answer> findByQuestionId(Integer questionId);

	public List<Answer> findByQuestion(Question question);
}
