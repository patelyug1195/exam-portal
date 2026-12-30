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

import com.exam.system.dao.DepartmentDao;
import com.exam.system.entity.Department;
import com.exam.system.service.impl.DepartmentServiceImpl;

@RestController
@RequestMapping("/department")
@CrossOrigin("*")
public class DepartmentController {

	@Autowired
	private DepartmentServiceImpl departmentService;
	
	//create department
	
	@PostMapping("/")
	public ResponseEntity<String> addDepartment(@RequestBody DepartmentDao departmentDao) throws Exception{
		
		return departmentService.addDepartment(departmentDao);
	}
	
	//update 
	@PutMapping("/{departmentId}")
	public DepartmentDao updateDepartment(@PathVariable("departmentId") Integer departmentId, @RequestBody DepartmentDao departmentDao) throws Exception {
		
		return departmentService.updateDepartment(departmentId, departmentDao);
	}
	
	//get all
	@GetMapping("/")
	public List<DepartmentDao> getAllDepartment(){
		
		return departmentService.getAllDepartment(); 
	}
	
	//get by Id
	
	@GetMapping("/{departmentId}")
	public DepartmentDao getDepartmentById(@PathVariable("departmentId") Integer departmentId) throws Exception {
		
		return departmentService.getDepartment(departmentId);
	}
	
	//delete
	@DeleteMapping("/{departmentId}")
	public DepartmentDao deleteDepartment(@PathVariable Integer departmentId) throws Exception{
		
		 return this.departmentService.deleteDepartment(departmentId);
	}
	
	//count department
	@GetMapping("/count-department")
	public Integer countDepartment() {
		return this.departmentService.countDepartment();
	}
	
	
	
}
