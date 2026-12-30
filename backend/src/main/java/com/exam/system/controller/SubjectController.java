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

import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Subject;
import com.exam.system.service.impl.SubjectServiceImpl;

@RestController
@RequestMapping("/subject")
@CrossOrigin("*")
public class SubjectController {

	@Autowired
	private SubjectServiceImpl subjectService;
	
	@PostMapping("/")
	public ResponseEntity<String> addSubject(@RequestBody SubjectDao subjectDao){

		return this.subjectService.addSubject(subjectDao);
	}
	
	@PutMapping("/{subjectId}")
	public ResponseEntity<String> updateSubject(@PathVariable("subjectId") Integer subjectId, @RequestBody SubjectDao subjectDao) throws Exception{
		
		return subjectService.updateSubject(subjectId, subjectDao);
	}
	
	@GetMapping("/")
	public List<SubjectDao> getAllSubject(){
		
		return this.subjectService.getAllSubject();
	}
	
	@GetMapping("/{subjectId}")
	public SubjectDao getSubjectById(@PathVariable("subjectId") Integer subjectId) throws Exception {
				
		return subjectService.getSubject(subjectId);
	}
	
	//delete by id
	@DeleteMapping("/{subjectId}")
	public SubjectDao deleteSubject(@PathVariable("subjectId") Integer subjectId ) throws Exception{
		
		return this.subjectService.deleteSubject(subjectId);
	}
	
	//get subject by yearId
	
	@GetMapping("/year/{yearId}")
	public List<SubjectDao> getSubjectByYearId(@PathVariable("yearId") Integer yearId) throws Exception{
		return this.subjectService.getSubjectByYearId(yearId);
	}
	
	//delete subject by YearId
	@DeleteMapping("/year/{yearId}")
	public List<SubjectDao> deletesubjectByYearId(@PathVariable("yearId") Integer yearId) throws Exception{
		return this.subjectService.deleteByYearId(yearId); 
	}
	
	//count subject
	@GetMapping("/count-subject")
	public Integer countSubject() {
		return this.subjectService.countSubject();
	}
}
