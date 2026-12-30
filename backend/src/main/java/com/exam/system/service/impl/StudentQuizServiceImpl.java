package com.exam.system.service.impl;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.system.dao.StudentQuizDao;
import com.exam.system.entity.Quiz;
import com.exam.system.entity.Student;
import com.exam.system.entity.StudentQuiz;
import com.exam.system.helper.CSVHelper;
import com.exam.system.repository.QuizRepository;
import com.exam.system.repository.StudentQueAnsRepository;
import com.exam.system.repository.StudentQuizRepository;
import com.exam.system.repository.StudentRepository;
import com.exam.system.service.StudentQuizService;

@Service
public class StudentQuizServiceImpl implements StudentQuizService {

	@Autowired
	private StudentQueAnsRepository studentQueAnsRepository;

	@Autowired
	private StudentQuizRepository studentQuizRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private QuizRepository quizRepository;

	@Autowired
	private ModelMapper modelMapper;

	// add details of student quiz
	@Override
	public StudentQuizDao addStudentQuiz(StudentQuizDao studentQuizDao) {

		Student student = this.studentRepository.findById(studentQuizDao.getStudent().getStudentId()).get();
		Integer quizId = studentQuizDao.getQuiz().getQuizId();
		Quiz quiz = this.quizRepository.findById(quizId).get();

		Double obtainMarks = this.studentQueAnsRepository.getObtainMarks(student.getStudentId(), quizId);

		// Agar koi bhi answer submit nahi hua (koi option select nahi kiya gaya),
		// to ye query null return karti hai - crash rokne ke liye 0.0 treat karo
		if (obtainMarks == null) {
			obtainMarks = 0.0;
		}

		StudentQuiz studentQuizData = new StudentQuiz();
		studentQuizData.setNoOfQuestionAttempt(studentQuizDao.getNoOfQuestionAttempt());
		studentQuizData.setNoOfAnswerCorrect(studentQuizDao.getNoOfAnswerCorrect());
		studentQuizData.setQuizStarttime(studentQuizDao.getQuizStarttime());
		studentQuizData.setQuizEndtime(studentQuizDao.getQuizEndtime());
		studentQuizData.setObtainMarks(obtainMarks);
		studentQuizData.setQuiz(quiz);
		studentQuizData.setStudent(student);
		studentQuizData.setTabSwitchCount(studentQuizDao.getTabSwitchCount());

		if (obtainMarks >= quiz.getPassingMarks()) {
			studentQuizData.setResultStatus("PASS");
		} else {
			studentQuizData.setResultStatus("FAIL");
		}
		this.studentQuizRepository.save(studentQuizData);

		return this.studentQuizToDao(studentQuizData);
	}

	// get result by quizId & studentId
	@Override
	public StudentQuizDao getStudentQuizByStuIdAndQuizId(Integer studentId, Integer quizId) {

		StudentQuiz studentQuiz = this.studentQuizRepository.findByStdentIdAndQuizId(studentId, quizId);

		if (studentQuiz == null) {
			return null;
		}

		StudentQuizDao studentQuizDao = this.studentQuizToDao(studentQuiz);

		return studentQuizDao;
	}

	// get result by quizId
	@Override
	public List<StudentQuizDao> getStudentQuizByQuizId(Integer quizId) {
		List<StudentQuiz> studentQuizList = this.studentQuizRepository.findByQuizId(quizId);
		List<StudentQuizDao> studentQuizDaoList = studentQuizList.stream()
				.map(stuQuiz -> this.studentQuizToDao(stuQuiz)).collect(Collectors.toList());
		return studentQuizDaoList;
	}

	// get attempted or not
	@Override
	public ResponseEntity<String> getQuizAttemptedOrNot(Integer studentId, Integer quizId) {
		StudentQuiz studentQuiz = this.studentQuizRepository.findByStdentIdAndQuizId(studentId, quizId);
		if (studentQuiz != null) {
			return ResponseEntity.status(HttpStatus.FOUND).body("You have already submitted quiz");
		}
//		return ResponseEntity.status(HttpStatus.OK).body("start the quiz");
		String responseMessage = "Best of Luck..!!";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	// get details of studentQuiz using quiz id
	@Override
	public List<StudentQuizDao> getStudentQuizByStudentId(Integer StudentId) {
		List<StudentQuiz> studentQuizList = this.studentQuizRepository.findByStudentId(StudentId);

		List<StudentQuizDao> studentQuizDaoList = studentQuizList.stream()
				.map(studentQuiz -> this.studentQuizToDao(studentQuiz)).collect(Collectors.toList());
		return studentQuizDaoList;
	}

	// download csv file
	@Override
	public ByteArrayInputStream load(Integer quizId) {
		List<StudentQuiz> studentQuiz = this.studentQuizRepository.findByQuizId(quizId);

		ByteArrayInputStream inStream = CSVHelper.dataToCSV(studentQuiz);
		return inStream;
	}

	public StudentQuizDao studentQuizToDao(StudentQuiz studentQuiz) {
		StudentQuizDao studentQuizDao = this.modelMapper.map(studentQuiz, StudentQuizDao.class);

		return studentQuizDao;
	}

	public StudentQuiz daoToStudentQuiz(StudentQuizDao studentQuizDao) {
		StudentQuiz studentQuiz = this.modelMapper.map(studentQuizDao, StudentQuiz.class);
		return studentQuiz;
	}

}