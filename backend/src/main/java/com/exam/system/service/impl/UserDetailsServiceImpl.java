package com.exam.system.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.exam.system.entity.Student;
import com.exam.system.repository.StudentRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Student user = this.studentRepository.findByusername(username);
		if (user == null) {
			System.out.println("User not found");
			throw new UsernameNotFoundException("No user found !!");
		}
		return user;
	}

}
