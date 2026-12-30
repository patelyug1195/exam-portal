package com.exam.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exam.system.entity.Year;

@Repository
public interface YearRepository extends JpaRepository<Year, Integer> {

//	@Query(value = "SELECT new com.exam.system.dao.DepartmentDao(d.departmentId, d.departmentName,d.departmentDesc)FROM Department d")
//	List<DepartmentDao> findByDepartmentId(Integer departmentId);

	@Query(value = "SELECT y FROM Year y "
			+ "WHERE y.isDeleted = false AND y.year = :year AND y.department.departmentId = :departmentId")
	public Year findByYearAndDepartment(String year, Integer departmentId);

	@Query(value = "SELECT y FROM Year y "
			+ " WHERE y.isDeleted=false AND y.department.departmentId = :departmentId ORDER BY y.updatedTime DESC")
	List<Year> findByDepartment(Integer departmentId);

	@Query(value = "SELECT y FROM Year y " + " WHERE y.isDeleted=false ORDER BY y.updatedTime DESC")
	List<Year> findByAllYearDesc();
}
