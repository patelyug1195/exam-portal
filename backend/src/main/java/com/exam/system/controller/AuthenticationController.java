package com.exam.system.controller;



import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exam.system.config.JwtUtil;
import com.exam.system.entity.JwtRequest;
import com.exam.system.entity.JwtResponse;
import com.exam.system.entity.Student;
import com.exam.system.service.impl.StudentServiceImpl;
import com.exam.system.service.impl.UserDetailsServiceImpl;

@RestController
@CrossOrigin("*")
public class AuthenticationController {

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserDetailsServiceImpl userDetailsService;
	
	@Autowired 
	private StudentServiceImpl studentService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	//generate token
	@PostMapping("/generate-token")
	public ResponseEntity<?> generateToken(@RequestBody JwtRequest jwtRequest) throws Exception{
		try {
			
			authenticate(jwtRequest.getUsername(), jwtRequest.getPassword());
		}
		catch (UsernameNotFoundException e) {
			e.printStackTrace();
			throw new Exception("User not found ");
		}
		
		UserDetails userDetails = this.userDetailsService.loadUserByUsername(jwtRequest.getUsername());
		String token = this.jwtUtil.generateToken(userDetails);
		
		return ResponseEntity.ok(new JwtResponse(token));
	}
	
	
	private void authenticate(String username, String password) throws Exception {
		try {
			
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
			
		}
		catch (DisabledException e) {
			throw new Exception("USER DISABLE" + e.getMessage());
		}
		catch(BadCredentialsException e) {
			throw new Exception("Invalid Credentials" +e.getMessage());
		}
	}
	
	//return the details of current user
	@GetMapping("/current-user")
	public Student getCurrentUser(Principal principal) {
		
		return ((Student)this.userDetailsService.loadUserByUsername(principal.getName()));
	}
	
	//forgot password
	
	@PutMapping("/forgot-password")
	public ResponseEntity<String> forgotPassword(@RequestParam("username") String username){
		return this.studentService.forgottPassword(username);
	}
}
