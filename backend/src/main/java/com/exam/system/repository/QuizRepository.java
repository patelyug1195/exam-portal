package com.exam.system.repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Integer> {

	@Query(value = "SELECT q FROM Quiz q " + "WHERE q.isDeleted=false ORDER BY q.updatedTime DESC")
	public List<Quiz> findByIsDeletedFalse();

	@Query(value = "SELECT q FROM Quiz q " + "WHERE q.isDeleted=false AND q.quizId = :quizId")
	public Quiz findByQuizId(Integer quizId);

	@Query(value = "SELECT q FROM Quiz q " + " WHERE q.isDeleted=false AND q.subject.subjectId = :subjectId "
			+ "ORDER BY q.updatedTime DESC")
	public List<Quiz> findBySubjectId(Integer subjectId);

	@Query(value = "SELECT q FROM Quiz q "
			+ "WHERE q.isDeleted=false AND q.active = true AND q.subject.subjectId = :subjectId "
			+ "ORDER BY q.startTime DESC")
	public List<Quiz> findBySubjectIdAndActive(Integer subjectId); // student side view

	@Query(value = "SELECT q FROM Quiz q WHERE q.startTime BETWEEN :startTime AND :endTime "
			+ "AND q.isDeleted=false AND q.active= true ORDER BY q.updatedTime DESC")
	public List<Quiz> findBetweenDate(Timestamp startTime, Timestamp endTime);

	@Query(value = "SELECT COUNT(q) FROM Quiz q WHERE q.isDeleted = false")
	public Integer countQuiz();

	// get quiz by department id
	@Query(value = "SELECT q FROM Quiz q "
			+ "WHERE q.isDeleted = false AND q.subject.department.departmentId = :departmentId")
	public List<Quiz> findByDepartmentId(Integer departmentId);

	// get quiz by year id
	@Query(value = "SELECT q FROM Quiz q " + "WHERE q.isDeleted = false AND q.subject.yearId = :yearId")
	public List<Quiz> findByYearId(Integer yearId);

	@Query(value = "SELECT q FROM Quiz q "
			+ "WHERE q.isDeleted = false AND :startTime BETWEEN q.startTime AND q.endTime")
	public Quiz findByStartDate(Timestamp startTime);

	// get quiz by year id and time wise student side view
	// NOTE: 'active = true' condition hataya gaya hai - ab scheduled (upcoming) quiz bhi
	// turant dikhega, sirf date-window (getQuizByYearId mein set hota hai) ke basis pe.
	@Query(value = "SELECT q FROM Quiz q "
			+ "WHERE q.isDeleted=false AND q.subject.subjectId = :subjectId AND q.startTime "
			+ "BETWEEN :startTime AND :endTime ORDER BY q.startTime DESC")
	public List<Quiz> findBySubjectIdAndDateWise(Integer subjectId, Timestamp startTime, Timestamp endTime);
}