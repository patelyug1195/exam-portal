package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.dao.DepartmentDao;
import com.exam.system.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

	@Query(value = "SELECT d FROM Department d " + "WHERE d.isDeleted = false AND d.departmentName = :departmentName")
	public Department findByDepartmentName(String departmentName);

	public List<Department> findByIsDeletedIsFalse();

	@Query(value = "SELECT d FROM Department d " + "WHERE d.isDeleted=false ORDER BY d.updatedTime DESC")
	public List<Department> findAllDepByDesc();

	@Query(value = "SELECT COUNT(d) FROM Department d " + "WHERE d.isDeleted = false ")
	public Integer countDepatment();
}
