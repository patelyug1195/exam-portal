package com.exam.system.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.exam.system.dao.ChangePassword;
import com.exam.system.dao.Email;
import com.exam.system.dao.StudentDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Role;
import com.exam.system.entity.Student;
import com.exam.system.entity.Year;
import com.exam.system.repository.DepartmentRepository;
import com.exam.system.repository.RoleRepository;
import com.exam.system.repository.StudentRepository;
import com.exam.system.repository.YearRepository;
import com.exam.system.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private DepartmentRepository departmentRepository;

	@Autowired
	private YearRepository yearRepository;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private EmailServiceImpl emailService;

	@Override
	public ResponseEntity<String> addStudent(StudentDao studentDao) throws Exception {

		Student student = this.daoToStudent(studentDao);
		Student local = this.studentRepository.findByusername(student.getUsername());
		Student stu = new Student();

		if (local != null) {
			return ResponseEntity.status(HttpStatus.FOUND).body("Username is already there..!!");
		} else {

			// get role_id
			Role role = roleRepository.findByRoleName("STUDENT");

			// get dep_id
			Integer departmentId = studentDao.getDepartment().getDepartmentId();
			Department department = departmentRepository.findById(departmentId).get();

			// get year_id
			Integer yearId = studentDao.getYear().getYearId();
			Year year = yearRepository.findById(yearId).get();

			String password = this.generateRandomPassword();

			stu = this.daoToStudent(studentDao);
			stu.setPassword(this.bCryptPasswordEncoder.encode(password));
			stu.setDepartment(department);
			stu.setYear(year);
			stu.setRole(role);
			System.out.println(password);

			this.studentRepository.save(stu);

			Thread thread = new Thread(() -> {
				Email email = new Email();
				email.setSubject("Welcome to Register Exam Portal Syatem");
				email.setMessage("<h2>Hello " + studentDao.getFirstName() + " " + studentDao.getLastName() + ",</h2>"
						+ "<h3>You are Registered for Exam Portal System.</h3>"
						+ "<p>Your Username And Password details are below"
						+ " please refer this username and password. You need to use the given username and password to "
						+ " attempt the quiz in your system.</p><br>" + "<h3>Username: " + studentDao.getUsername()
						+ "<br>Password: <b>" + password + "</b></h3>" + "<h3>Link- "
						+ "<a href=\"http://localhost:4200\">http://localhost:4200/</a> </h3>");
				email.setTo(studentDao.getEmail());

				this.emailService.sendEmail(email.getSubject(), email.getMessage(), email.getTo());
			});
			thread.start();
		}
		String responseMessage = "Student added successfully";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// update student
	@Override
	public StudentDao updateStudent(Integer studentId, StudentDao studentDao) throws Exception {
		Student student = this.studentRepository.findById(studentId).get();

		// get dep_id
		Integer departmentId = studentDao.getDepartment().getDepartmentId();
		Department department = departmentRepository.findById(departmentId).get();

		// get year_id
		Integer yearId = studentDao.getYear().getYearId();
		Year year = yearRepository.findById(yearId).get();

		student.setFirstName(studentDao.getFirstName());
		student.setLastName(studentDao.getLastName());
		student.setEmail(studentDao.getEmail());
		student.setUsername(studentDao.getUsername());
//		student.setPassword(this.bCryptPasswordEncoder.encode(studentDao.getPassword()));
		student.setPhone(studentDao.getPhone());
		student.setDepartment(department);
		student.setYear(year);

		this.studentRepository.save(student);

		return this.studentToDao(student);
	}

	// get all
	@Override
	public List<StudentDao> getAllStudent() {
		List<Student> student = this.studentRepository.findStudentList();
		List<StudentDao> studentDao = student.stream().map(stu -> this.studentToDao(stu)).collect(Collectors.toList());

		return studentDao;
	}

	/// get student
	@Override
	public StudentDao getStudent(Integer studentId) throws Exception {
		Student student = studentRepository.findById(studentId).get();

		Boolean flag = student.getIsDeleted();
		if (flag == true) {
			System.out.println("Student is not present");
			throw new Exception("Student is not present..!!");
		}
		return this.studentToDao(student);

	}

	// delete student

	@Override
	public StudentDao deleteStudent(Integer studentId) {
		Student student = studentRepository.findById(studentId).get();
		if (student != null) {
//			this.studentRepository.deleteById(studentId);
			student.setIsDeleted(true);
			this.studentRepository.save(student);
		}

		return studentToDao(student);
	}

	// delete by department
	@Override
	public List<Student> deleteByDepartmentId(Integer departmentId) throws Exception {
		Department departmentData = departmentRepository.findById(departmentId).get();
		List<Student> student = Arrays.asList();

//		Boolean flag = departmentData.getIsDeleted(); 
//		
//		if(flag == true) {
//			System.out.println("Department is not present..!!");
//			throw new Exception("Department is not present..!!");
//		}
//		
		if (departmentData != null) {
			student = studentRepository.findByDepartment(departmentData);
			for (int i = 0; i < student.size(); i++) {
//				this.studentRepository.deleteById(student.get(i).getStudentId());

				student.get(i).setIsDeleted(true);
				this.studentRepository.save(student.get(i));
			}

		}

		return student;

	}

	// delete by yearId

	@Override
	public List<StudentDao> deleteByYearId(Integer yearId) {
		Year yearData = this.yearRepository.findById(yearId).get();

		List<Student> student = Arrays.asList();

		if (yearData != null) {
			student = this.studentRepository.findByYear(yearData);
			for (int i = 0; i < student.size(); i++) {
//				this.studentRepository.deleteById(student.get(i).getStudentId());
				student.get(i).setIsDeleted(true);
				studentRepository.save(student.get(i));
			}
		} else {
			throw new EntityNotFoundException("Entity with id " + yearId + " not found");
		}

		List<StudentDao> studentDao = student.stream().map(stu -> this.studentToDao(stu)).collect(Collectors.toList());

		return studentDao;
	}

	// change password
	@Override
	public ResponseEntity<String> changePassword(ChangePassword changePassword) throws Exception {

		Student student = this.studentRepository.findByusername(changePassword.getUsername());
		if (student == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
		}

		Boolean check = this.bCryptPasswordEncoder.matches(changePassword.getOldPassword(), student.getPassword());
		if (!check) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Password is not match");
		}
		if (this.bCryptPasswordEncoder.matches(changePassword.getNewPassword(), student.getPassword())) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please enter a valid new password");
		}
		if (check) {
			student.setPassword(this.bCryptPasswordEncoder.encode(changePassword.getNewPassword()));
			this.studentRepository.save(student);
		}

		return ResponseEntity.status(HttpStatus.OK).body("Password change Successfully");
	}

	// forgot password
	@Override
	public ResponseEntity<String> forgottPassword(String username) {

		Student student = this.studentRepository.findByusername(username);
		if (student != null) {

			String password = this.generateRandomPassword();

			student.setPassword(bCryptPasswordEncoder.encode(password));
			this.studentRepository.save(student);

			Thread thread = new Thread(() -> {
				Email mail = new Email();
				mail.setSubject("Exam Portal System - new Password");
				mail.setMessage("<h2>Hello " + student.getFirstName() + " " + student.getLastName() + ",</h2>"
						+ "<h4>Your new generated password for <b>EXAM PORTAL SYSTEM</b> is bellow. "
						+ "pleae refere this password and login your system.</h4>" + "<h3>New Password: "
						+ "<span style=\"color: green;\">" + password + "</span></h3>");
				mail.setTo(student.getEmail());

				this.emailService.sendEmail(mail.getSubject(), mail.getMessage(), mail.getTo());

			});
			thread.start();

		}

		String responseMessage = "Your new password has been sent to your registered email address";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());

	}

	// count active student
	@Override
	public Integer countActiveStudent() {
		Integer countStudent = this.studentRepository.countActiveStudent();
		return countStudent;
	}

	// generate random passsword
	public String generateRandomPassword() {

		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

		StringBuilder sb = new StringBuilder();
		Random random = new Random();

		for (int i = 0; i < 8; i++) {

			int index = random.nextInt(alphabet.length());

			char randomChar = alphabet.charAt(index);

			sb.append(randomChar);
		}
		String randomString = sb.toString();

		return randomString;
	}

	public Student daoToStudent(StudentDao studentDao) {
		Student student = this.modelMapper.map(studentDao, Student.class);
		return student;
	}

	public StudentDao studentToDao(Student student) {
		StudentDao studentDao = this.modelMapper.map(student, StudentDao.class);
		return studentDao;
	}

//	String responseMessage = "Your password reset link has been sent to your email address";
//    JSONObject responseJson = new JSONObject();
//    responseJson.put("message", responseMessage);
//    return ResponseEntity.ok(responseJson.toString());
//	

}
