package com.exam.system.service.impl;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.system.dao.DepartmentDao;
import com.exam.system.dao.StudentDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Student;
import com.exam.system.repository.DepartmentRepository;
import com.exam.system.repository.StudentRepository;
import com.exam.system.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private SubjectServiceImpl subjectService;

	@Autowired
	private StudentServiceImpl studentService;

	@Autowired
	private YearServiceImpl yearService;

	@Autowired
	private QuizServiceImpl quizService;

	// create department
	@Override
	public ResponseEntity<String> addDepartment(DepartmentDao departmentDao) throws Exception {

		Department dep = this.departmentRepository.findByDepartmentName(departmentDao.getDepartmentName());
		Department saveDepartment = new Department();

		if (dep != null) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Department already there..!!");
		} else {
			Department department = this.daoToDepartment(departmentDao);
			saveDepartment = this.departmentRepository.save(department);
		}

		String responseMessage = "Department added successfully";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// update department
	@Override
	public DepartmentDao updateDepartment(Integer departmentId, DepartmentDao departmentDao) throws Exception {

		Department department = departmentRepository.findById(departmentId).get();
		Boolean flag = department.getIsDeleted();

		Department updateDep = new Department();

		if (flag == true) {
			System.out.println("Department not found");
			throw new Exception("Department is not found..!!");
		}

		else {
			department.setDepartmentName(departmentDao.getDepartmentName());
			department.setDepartmentDesc(departmentDao.getDepartmentDesc());

			updateDep = departmentRepository.save(department);
		}

		return this.depatmentToDao(updateDep);
	}

	// get all department

	@Override
	public List<DepartmentDao> getAllDepartment() {

		List<Department> department = this.departmentRepository.findAllDepByDesc();
		List<DepartmentDao> departmentDao = department.stream().map(dep -> this.depatmentToDao(dep))
				.collect(Collectors.toList());

		return departmentDao;
	}

	// get department
	@Override
	public DepartmentDao getDepartment(Integer departmentId) throws Exception {

		Department department = departmentRepository.findById(departmentId).get();

		Boolean flag = department.getIsDeleted();

		if (flag == true) {
			System.out.println("Department not found");
			throw new Exception("Department is not found..!!");

		}

		return this.depatmentToDao(department);
	}

	// delete department by id
	@Override
	public DepartmentDao deleteDepartment(Integer departmentId) throws Exception {

		Department departmentData = departmentRepository.findById(departmentId).get();

		if (departmentData != null) {

			this.studentService.deleteByDepartmentId(departmentId);
			// delete quiz
			this.quizService.deleteQuizByDeprtmentId(departmentId);
			this.subjectService.deleteByDepartmentId(departmentId);
			this.yearService.deleteByDepId(departmentId);

			departmentData.setIsDeleted(true);
			this.departmentRepository.save(departmentData);
		}

		else {
			throw new EntityNotFoundException("Entity with id " + departmentId + " not found");
		}

		return this.depatmentToDao(departmentData);
	}

	// count department
	@Override
	public Integer countDepartment() {
		Integer countDepartment = this.departmentRepository.countDepatment();
		return countDepartment;
	}

	public Department daoToDepartment(DepartmentDao departmentDao) {

		Department department = this.modelMapper.map(departmentDao, Department.class);
//	    Department department = new Department();
//		department.setDepartmentId(departmentDao.getDepartmentId());
//		department.setDepartmentName(departmentDao.getDepartmentName());
//		department.setDepartmentDesc(departmentDao.getDepartmentDesc());

		return department;
	}

	public DepartmentDao depatmentToDao(Department department) {

		DepartmentDao departmentDao = this.modelMapper.map(department, DepartmentDao.class);
//		DepartmentDao departmentDao = new DepartmentDao();
//		departmentDao.setDepartmentId(department.getDepartmentId());
//		departmentDao.setDepartmentName(department.getDepartmentName());
//		departmentDao.setDepartmentDesc(department.getDepartmentDesc());

		return departmentDao;
	}

}
