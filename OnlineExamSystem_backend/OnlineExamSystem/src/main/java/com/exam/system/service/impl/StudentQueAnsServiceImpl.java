package com.exam.system.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exam.system.dao.QuestionDao;
import com.exam.system.dao.StudentQueAnsDao;
import com.exam.system.entity.Answer;
import com.exam.system.entity.Question;
import com.exam.system.entity.Student;
import com.exam.system.entity.StudentQueAns;
import com.exam.system.repository.AnswerRepository;
import com.exam.system.repository.QuestionRepository;
import com.exam.system.repository.StudentQueAnsRepository;
import com.exam.system.repository.StudentRepository;
import com.exam.system.service.StudentQueAnsService;

@Service
public class StudentQueAnsServiceImpl implements StudentQueAnsService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private StudentQueAnsRepository studentQueAnsRepository;

	@Autowired
	private QuestionServiceImpl questionService;

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private AnswerRepository answerRepository;

	@Autowired
	private QuestionRepository questionRepository;

	@Autowired
	private StudentQuizServiceImpl studentQuizService;

	@Override
	public List<StudentQueAnsDao> addStudentQueAns(List<StudentQueAnsDao> studentQueAnsDaoList) {

		Integer studentId = studentQueAnsDaoList.get(0).getStudent().getStudentId();
		Integer quizId = studentQueAnsDaoList.get(0).getQuestion().getQuiz().getQuizId();

//		this.studentQuizService.getQuizAttemptedOrNot(studentId, quizId);

		List<StudentQueAns> studentQueAnsList = new ArrayList<>();

		studentQueAnsDaoList.forEach(studentQueAnsDao -> {

			Student student = this.studentRepository.findById(studentQueAnsDao.getStudent().getStudentId()).get();
			Answer answer = this.answerRepository.findById(studentQueAnsDao.getAnswer().getAnswerId()).get();
			Question question = this.questionRepository.findById(studentQueAnsDao.getQuestion().getQuestionId()).get();

			StudentQueAns studentQueAns = new StudentQueAns();
			studentQueAns.setAnswer(answer);
			studentQueAns.setQuestion(question);
			studentQueAns.setStudent(student);
			studentQueAns.setQuestionMarks(studentQueAnsDao.getQuestionMarks());
			this.studentQueAnsRepository.save(studentQueAns);
			studentQueAnsList.add(studentQueAns);

		});

		List<StudentQueAnsDao> stuQueAnsDaoList = studentQueAnsList.stream()
				.map(studentQueAns -> this.studentQueAnsToDao(studentQueAns)).collect(Collectors.toList());

//		QuestionDao questionDao = this.questionService.getQuestionById(studentQueAnsDao.getQuestion().getQuestionId());
//		Question question = this.questionService.daoToQuestion(questionDao);
//		
//		Student student = this.studentRepository.findById(studentQueAnsDao.getStudent().getStudentId()).get();
//		
//		Answer answer = this.answerRepository.findById(studentQueAnsDao.getAnswer().getAnswerId()).get();
//		
//		StudentQueAns studentQueAns = new StudentQueAns();
//		studentQueAns.setAnswer(answer);
//		studentQueAns.setQuestion(question);
//		studentQueAns.setStudent(student);
//		studentQueAns.setQuestionMarks(studentQueAnsDao.getQuestionMarks());
//		this.studentQueAnsRepository.save(studentQueAns);

//		return this.studentQueAnsToDao(studentQueAns);

		return stuQueAnsDaoList;
	}

	public StudentQueAnsDao studentQueAnsToDao(StudentQueAns studentQueAns) {
		StudentQueAnsDao studentQueAnsDao = this.modelMapper.map(studentQueAns, StudentQueAnsDao.class);
		return studentQueAnsDao;
	}

	public StudentQueAns daoToStudentQueAns(StudentQueAnsDao studentQueAnsDao) {
		StudentQueAns studentQueAns = this.modelMapper.map(studentQueAnsDao, StudentQueAns.class);
		return studentQueAns;
	}

}
