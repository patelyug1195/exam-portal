package com.exam.system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.system.dao.RoleDao;
import com.exam.system.entity.Role;


@RestController
@RequestMapping("/role")
public class RoleController {

	@PostMapping("/")
	public ResponseEntity<?> addRole(@RequestBody RoleDao roleDao){
		Role role = new Role();
		return ResponseEntity.ok("role add");
	}
	
	@PutMapping("/{roleId}")
	public Role updateRole(@PathVariable("roleId") RoleDao roleDao) {
		Role role = new Role();
		return role;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllRole(){
		Role role = new Role();
		return ResponseEntity.ok("get all role" + role);
	}
	
	@GetMapping("/{roleId}")
	public Role getYearById(@PathVariable("roleId") Integer roleId) {
		
		Role role = new Role();
		return role;
	}
	
	@DeleteMapping("/{roleId}")
	public ResponseEntity<?> deleteRole(@PathVariable("roleId") Integer roleId){
		Role role = new Role();
		return ResponseEntity.ok("role deleted");
	}
}
