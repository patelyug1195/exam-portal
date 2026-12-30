package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.exam.system.dao.YearDao;
import com.exam.system.entity.Year;

public interface YearService {

	//create 
	public ResponseEntity<String> addYear(YearDao yearDao) throws Exception;
	
	//update
	public ResponseEntity<String> updateYear(Integer yearId,YearDao yearDao) throws Exception;
	
	//get all
	public List<YearDao> getAllYear();
	
	//get 
	public YearDao getYear(Integer YearId) throws Exception;
	
	//get by depId
	public List<YearDao> getYearByDepId(Integer departmentId) throws Exception;
	
	//delete
	public YearDao deleteYear(Integer yearId) throws Exception;
	
	//delete by depId
	public List<YearDao> deleteByDepId(Integer departmentId) throws Exception;
	

	
	
}
