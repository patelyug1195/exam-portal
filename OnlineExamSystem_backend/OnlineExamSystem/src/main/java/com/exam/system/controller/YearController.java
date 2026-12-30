package com.exam.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.system.dao.YearDao;
import com.exam.system.entity.Year;
import com.exam.system.service.YearService;
import com.exam.system.service.impl.YearServiceImpl;

@RestController
@RequestMapping("/year")
@CrossOrigin("*")
public class YearController {

	@Autowired 
	private YearServiceImpl yearService;
	
	//create year
	
	@PostMapping("/")
	public ResponseEntity<String> addYear(@RequestBody YearDao yearDao) throws Exception{
		
		return yearService.addYear(yearDao);
	}
	
	//update year
	
	@PutMapping("/{yearId}")
	public ResponseEntity<String> updateYear(@PathVariable("yearId") Integer yearId, @RequestBody YearDao yearDao) throws Exception {
		
		return yearService.updateYear(yearId, yearDao);
	}
	
	//get all year
	@GetMapping("/")
	public List<YearDao> getAllYear(){
		
		
		return this.yearService.getAllYear();
	}
	
	//get year
	@GetMapping("/{yearId}")
	public YearDao getYearById(@PathVariable("yearId") Integer yearId) throws Exception {
		
		return yearService.getYear(yearId);
	}
	
	//get year by depId
	
	@GetMapping("department/{departmentId}")
	public List<YearDao> getYearByDepId(@PathVariable("departmentId") Integer departmentId) throws Exception{
		return yearService.getYearByDepId(departmentId);
	}
	
	//delete year
	@DeleteMapping("{yearId}")
	public YearDao deleteYear(@PathVariable("yearId") Integer yearId) throws Exception{
		
		return this.yearService.deleteYear(yearId);
	}
	
	//delete year by depId
	@DeleteMapping("department/{departmentId}")
	public List<YearDao> yearByDepId(@PathVariable("departmentId") Integer departmentId) throws Exception{
		return this.yearService.deleteByDepId(departmentId);
	}
}
