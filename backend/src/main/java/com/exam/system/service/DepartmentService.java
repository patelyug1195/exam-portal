package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import java.util.List;

import com.exam.system.dao.DepartmentDao;
import com.exam.system.entity.Department;

public interface DepartmentService {
	
	//create department
	public ResponseEntity<String> addDepartment(DepartmentDao departmentDao) throws Exception;
	
	//update department
	public DepartmentDao updateDepartment(Integer departmentId, DepartmentDao departmentDao) throws Exception;
	
	//get all department
//	public ResponseEntity<List<DepartmentDao>> getAllDepartment();
	public List<DepartmentDao> getAllDepartment();
	
	//get department
	public DepartmentDao getDepartment(Integer departmentId) throws Exception;
	
	//delete department
	public DepartmentDao deleteDepartment(Integer departmentId) throws Exception;
	
	//count department
	public Integer countDepartment();
}
