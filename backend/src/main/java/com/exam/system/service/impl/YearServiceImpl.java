package com.exam.system.service.impl;

import java.util.Arrays;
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
import com.exam.system.dao.YearDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Year;
import com.exam.system.repository.DepartmentRepository;
import com.exam.system.repository.YearRepository;
import com.exam.system.service.YearService;

@Service
public class YearServiceImpl implements YearService {

	@Autowired
	private YearRepository yearRepository;

	@Autowired
	DepartmentRepository departmentRepository;

	@Autowired
	StudentServiceImpl studentService;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private SubjectServiceImpl subjectService;

	@Autowired
	private QuizServiceImpl quizService;

	// create year
	@Override
	public ResponseEntity<String> addYear(YearDao yearDao) throws Exception {

		Year yearData = this.yearRepository.findByYearAndDepartment(yearDao.getYear(),
				yearDao.getDepartment().getDepartmentId());

		if (yearData != null) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Year is already there...!!");
		}

		Integer departmentId = yearDao.getDepartment().getDepartmentId();
		Year year = new Year();
		year.setYearId(yearDao.getYearId());
		year.setYear(yearDao.getYear());

		if (departmentId != null) {
			Department department = departmentRepository.findById(departmentId).get();
			year.setDepartment(department);
		}
		
		this.yearRepository.save(year);

		String responseMessage = "Year added successfully";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// update Year

	@Override
	public ResponseEntity<String> updateYear(Integer yearId, YearDao yearDao) throws Exception {

		Year year = this.yearRepository.findById(yearId).get();
		Year yearData = this.yearRepository.findByYearAndDepartment(yearDao.getYear(),
				yearDao.getDepartment().getDepartmentId());

		if (yearData != null && yearData.getYearId() != year.getYearId()) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Year is already there..!!");
		}

		Integer departmentId = yearDao.getDepartment().getDepartmentId();
		Department department = departmentRepository.findById(departmentId).get();

		year.setYear(yearDao.getYear());
		year.setDepartment(department);
		this.yearRepository.save(year);

		String responseMessage = "Year updated successfully..!!";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// get all year
	@Override
	public List<YearDao> getAllYear() {
		List<Year> year = this.yearRepository.findByAllYearDesc();
		List<YearDao> yearDao = year.stream().map(y -> this.yearToDao(y)).collect(Collectors.toList());

		return yearDao;
	}

	// get year
	@Override
	public YearDao getYear(Integer YearId) throws Exception {

		Year year = yearRepository.findById(YearId).get();

		Boolean flag = year.getIsDeleted();

		if (flag == true) {
			System.out.println("year not found");
			throw new Exception("year is not found..!!");

		}

		return this.yearToDao(year);
	}

	// get year by depId
	@Override
	public List<YearDao> getYearByDepId(Integer departmentId) throws Exception {

		List<Year> year = this.yearRepository.findByDepartment(departmentId);
		List<YearDao> yearDao = year.stream().map(y -> this.yearToDao(y)).collect(Collectors.toList());

		return yearDao;
	}

	// delete year
	@Override
	public YearDao deleteYear(Integer yearId) throws Exception {

		Year year = this.yearRepository.findById(yearId).get();

		if (year != null) {
			this.studentService.deleteByYearId(yearId);
			this.quizService.deleteQuizByYearId(yearId);
			this.subjectService.deleteByYearId(yearId);
//			this.yearRepository.deleteById(yearId);
			year.setIsDeleted(true);
			yearRepository.save(year);
		}

		return this.yearToDao(year);
	}

	// delete by depId

	@Override
	public List<YearDao> deleteByDepId(Integer departmentId) throws Exception {

		Department departmentData = this.departmentRepository.findById(departmentId).get();
		List<Year> year = Arrays.asList();

		Boolean flag = departmentData.getIsDeleted();

		if (flag == true) {
			System.out.println("Department is not present..!!");
			throw new Exception("Department is not present..!!");
		}

		if (departmentData != null) {
			year = yearRepository.findByDepartment(departmentId);
			for (int i = 0; i < year.size(); i++) {
//				this.yearRepository.deleteById(year.get(i).getYearId());

				year.get(i).setIsDeleted(true);
				this.yearRepository.save(year.get(i));
			}
		}

		List<YearDao> yearDao = year.stream().map(y -> this.yearToDao(y)).collect(Collectors.toList());

		return yearDao;
	}

	public Year daoToYear(YearDao yearDao) {
		Year year = this.modelMapper.map(yearDao, Year.class);
		return year;
	}

	public YearDao yearToDao(Year year) {
		YearDao yearDao = this.modelMapper.map(year, YearDao.class);
		return yearDao;
	}

}
