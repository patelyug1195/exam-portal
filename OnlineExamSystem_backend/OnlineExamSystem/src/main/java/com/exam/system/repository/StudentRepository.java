package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.exam.system.dao.StudentDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Student;
import com.exam.system.entity.Year;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

	public Student findByusername(String username);

	public List<Student> findByDepartment(Department department);

	public Student deleteByDepartment(Department department);

	public List<Student> findByYear(Year year);

//	@Query(value="SELECT new com.exam.system.entity.Student(s.studentId,s.firstName,s.lastName,s.username,s.email,s.phone,s.password,s.department,s.year)FROM Student s WHERE s.department.departmentId!=null")
	public List<Student> findByDepartmentIsNotNull();

	@Query(value = "SELECT s FROM Student s WHERE s.isDeleted=false AND s.department != null ORDER BY s.updatedTime DESC")
	public List<Student> findStudentList();

	@Query(value = "SELECT s FROM Student s "
			+ "WHERE s.isDeleted=false AND s.department != null AND s.year.yearId = :yearId")
	public List<Student> findByYearId(Integer yearId);

	@Query(value = "SELECT COUNT(s) FROM Student s "
			+ "WHERE s.isDeleted = false AND s.enable = true AND s.department != null")
	public Integer countActiveStudent();
}