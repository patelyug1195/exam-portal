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

import com.exam.system.dao.ResultDao;
import com.exam.system.entity.Result;

@RestController
@RequestMapping("/result")
public class ResultController {

	@PostMapping("/")
	public ResponseEntity<?> addResult(@RequestBody ResultDao resultDao){
		
		Result result = new Result();
		return ResponseEntity.ok("result add");
	}
	
	@PutMapping("/{resultId}")
	public Result updateResult(@PathVariable("resultId")Integer resultId, @RequestBody ResultDao resultDao) {
		
		Result result = new Result();
		return result;
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAllResult(){
		Result result = new Result();
		return ResponseEntity.ok("get all result");
	}
	
	@GetMapping("/{resultId}")
	public Result getResultById(@PathVariable("resultId") Integer resultId) {
		
		Result result = new Result();
		return result;
	}
	
	@DeleteMapping("/{resultId}")
	public ResponseEntity<?> deleteResult(@PathVariable("resultId") Integer resultId){
		
		Result result = new Result();
		return ResponseEntity.ok("result deleted");
	}
}
