package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Subject;
import com.exam.system.entity.Year;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {

	@Query(value = "SELECT s FROM Subject s "
			+ "WHERE s.isDeleted=false AND s.yearId = :yearId ORDER BY s.updatedTime DESC")
	public List<Subject> findByYearId(Integer yearId);

	@Query(value = "SELECT s FROM Subject s "
			+ "WHERE s. isDeleted = false AND LOWER(s.subjectName) = :subjectName AND s.yearId = :yearId")
	public Subject findBySubjectNameAndYearId(String subjectName, Integer yearId);

	public List<Subject> findByDepartment(Department department); // use subject delete using department

	@Query(value = "SELECT s FROM Subject s " + "WHERE s.isDeleted=false ORDER BY s.updatedTime DESC")
	public List<Subject> findByIsDeletedIsFalse();

	@Query(value = "SELECT COUNT(s) FROM Subject s " + "WHERE s.isDeleted = false")
	public Integer countSubject();
}
