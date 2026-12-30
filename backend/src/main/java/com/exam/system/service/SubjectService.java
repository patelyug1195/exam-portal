package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Subject;

public interface SubjectService {

	//create
	public ResponseEntity<String> addSubject(SubjectDao subjectDao);
	
	//updated
	public ResponseEntity<String> updateSubject(Integer subjectId, SubjectDao subjectDao) throws Exception;
	
	//get all
	public List<SubjectDao> getAllSubject();
	
	//get
	public SubjectDao getSubject(Integer subjectId) throws Exception;
	
	//delete
	public SubjectDao deleteSubject(Integer subjectId) throws Exception;
	
	//delete by yearId
	public List<SubjectDao> deleteByYearId(Integer yearId) throws Exception;
	
	//delete by DepId
	public List<SubjectDao> deleteByDepartmentId(Integer departmentId);
	
	//get Subject by yearId
	public List<SubjectDao> getSubjectByYearId(Integer yearId) throws Exception;
	
	//count Subject
	public Integer countSubject();
}
