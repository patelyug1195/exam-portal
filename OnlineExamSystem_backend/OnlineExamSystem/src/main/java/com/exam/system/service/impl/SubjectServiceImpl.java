package com.exam.system.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.system.dao.DepartmentDao;
import com.exam.system.dao.Email;
import com.exam.system.dao.StudentDao;
import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Student;
import com.exam.system.entity.Subject;
import com.exam.system.entity.Year;
import com.exam.system.repository.DepartmentRepository;
import com.exam.system.repository.SubjectRepository;
import com.exam.system.repository.YearRepository;
import com.exam.system.service.SubjectService;

@Service
public class SubjectServiceImpl implements SubjectService {

	@Autowired
	private SubjectRepository subjectRepository;

	@Autowired
	private DepartmentRepository departmentRepository;

	@Autowired
	private YearRepository yearRepository;

	@Autowired
	QuizServiceImpl quizService;

	@Autowired
	private ModelMapper modelMapper;

	// create
	@Override
	public ResponseEntity<String> addSubject(SubjectDao subjectDao) {

		Subject subjectData = this.subjectRepository
				.findBySubjectNameAndYearId(subjectDao.getSubjectName().toLowerCase(), subjectDao.getYearId());
		if (subjectData != null) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Subject is already there..!!");
		}

		Integer departmentId = subjectDao.getDepartment().getDepartmentId();
		Department department = departmentRepository.findById(departmentId).get();

		Subject subject = this.daoToSubject(subjectDao);

		subject.setDepartment(department);
		this.subjectRepository.save(subject);

		String responseMessage = "Subject added successfully..!!";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// update
	@Override
	public ResponseEntity<String> updateSubject(Integer subjectId, SubjectDao subjectDao) throws Exception {

		Subject subject = subjectRepository.findById(subjectId).get();
		Subject subjectData = this.subjectRepository
				.findBySubjectNameAndYearId(subjectDao.getSubjectName().toLowerCase(), subjectDao.getYearId());

		if (subjectData != null && subjectData.getSubjectId() != subject.getSubjectId()) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Subject is already there..!!");

		}
		Integer departmentId = subjectDao.getDepartment().getDepartmentId();
		Department department = departmentRepository.findById(departmentId).get();

		subject.setSubjectName(subjectDao.getSubjectName());
		subject.setSubjectDesc(subjectDao.getSubjectDesc());
		subject.setYearId(subjectDao.getYearId());
		subject.setDepartment(department);

		Subject updateSubject = subjectRepository.save(subject);

		String responseMessage = "Subject updated successfully..!!";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// get all
	@Override
	public List<SubjectDao> getAllSubject() {
		List<Subject> subject = this.subjectRepository.findByIsDeletedIsFalse();
		List<SubjectDao> subjectDaoList = subject.stream().map(sub -> {
			SubjectDao subjectDao = this.subjectToDao(sub);

			Year year = this.yearRepository.findById(subjectDao.getYearId()).get();
			subjectDao.setYear(year.getYear());

			return subjectDao;
		}).collect(Collectors.toList());
		return subjectDaoList;
	}

	// get
	@Override
	public SubjectDao getSubject(Integer subjectId) throws Exception {

		Subject subject = subjectRepository.findById(subjectId).get();
		Boolean flag = subject.getIsDeleted();

		if (flag == true) {
			System.out.println("subject is not present..!!");
			throw new Exception("subject is not present..!!");
		}

		return this.subjectToDao(subject);
	}

	// delete
	@Override
	public SubjectDao deleteSubject(Integer subjectId) throws Exception {

		Subject subjectData = this.subjectRepository.findById(subjectId).get();
		if (subjectData != null) {

			this.quizService.deleteQuizBySubjectId(subjectId); // delete quiz using subId
//			this.subjectRepository.deleteById(subjectId);
			subjectData.setIsDeleted(true);
			this.subjectRepository.save(subjectData);
		}

		return this.subjectToDao(subjectData);
	}

	// get subject by yearId
	@Override
	public List<SubjectDao> getSubjectByYearId(Integer yearId) throws Exception {

		List<Subject> subject = this.subjectRepository.findByYearId(yearId);
		List<SubjectDao> subjectDao = subject.stream().map(sub -> this.subjectToDao(sub)).collect(Collectors.toList());

		return subjectDao;
	}

	// delete subject by yearId
	@Override
	public List<SubjectDao> deleteByYearId(Integer yearId) throws Exception {
		Year yearData = this.yearRepository.findById(yearId).get();

		List<Subject> subject = Arrays.asList();

//		Boolean flag = yearData.getIsDeleted();
//		if (flag == true) {
//			System.out.println("Year is not present");
//			throw new Exception("Year is not present..!!");
//		}
		if (yearData != null) {
			subject = this.subjectRepository.findByYearId(yearData.getYearId());
			for (int i = 0; i < subject.size(); i++) {
				subject.get(i).setIsDeleted(true);
				this.subjectRepository.save(subject.get(i));
			}
		}
		List<SubjectDao> subjectDao = subject.stream().map(sub -> this.subjectToDao(sub)).collect(Collectors.toList());

		return subjectDao;
	}

	// delete by depId

	@Override
	public List<SubjectDao> deleteByDepartmentId(Integer departmentId) {
		Department department = this.departmentRepository.findById(departmentId).get();
		List<Subject> subject = Arrays.asList();
		if (department != null) {
			subject = this.subjectRepository.findByDepartment(department);
			for (int i = 0; i < subject.size(); i++) {
				subject.get(i).setIsDeleted(true);
				this.subjectRepository.save(subject.get(i));
			}
		}
		List<SubjectDao> subjectDao = subject.stream().map(sub -> this.subjectToDao(sub)).collect(Collectors.toList());

		return subjectDao;
	}

	// count subject
	@Override
	public Integer countSubject() {
		Integer countSubject = this.subjectRepository.countSubject();
		return countSubject;
	}

	public Subject daoToSubject(SubjectDao subjectDao) {
		Subject subject = this.modelMapper.map(subjectDao, Subject.class);
		return subject;
	}

	public SubjectDao subjectToDao(Subject subject) {
		SubjectDao subjectDao = this.modelMapper.map(subject, SubjectDao.class);
		return subjectDao;
	}

}
