package com.exam.system.service;

import java.util.List;

import com.exam.system.dao.StudentQueAnsDao;

public interface StudentQueAnsService {

	//add student_quiz details
	public List<StudentQueAnsDao> addStudentQueAns(List<StudentQueAnsDao> studentQueAnsDaoList);
}
