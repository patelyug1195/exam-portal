package com.exam.system.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exam.system.dao.AnswerDao;
import com.exam.system.dao.QuestionDao;
import com.exam.system.dao.QuizDao;
import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Answer;
import com.exam.system.entity.Question;
import com.exam.system.entity.Quiz;
import com.exam.system.repository.AnswerRepository;
import com.exam.system.repository.QuestionRepository;
import com.exam.system.repository.QuizRepository;
import com.exam.system.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private QuizRepository quizRepository;

	@Autowired
	private QuestionRepository questionRepository;

	@Autowired
	AnswerRepository answerRepository;

	@Override
	public QuestionDao createQuestion(QuestionDao questionDao) {

		Quiz quiz = this.quizRepository.findById(questionDao.getQuiz().getQuizId()).get();

		Question question = new Question();
//		question = this.daoToQuestion(questionDao);
		question.setQuestionId(questionDao.getQuestionId());
		question.setQueContent(questionDao.getQueContent());
		question.setQuestionMarks(questionDao.getQuestionMarks());
		question.setQuiz(quiz);
		this.questionRepository.save(question);

//		List<Answer> ans = new ArrayList<>();
		List<AnswerDao> answerList = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			Answer answer = new Answer();
			answer.setAnsContent(questionDao.getAnswer().get(i).getAnsContent());
			answer.setIsCorrect(questionDao.getAnswer().get(i).getIsCorrect());
			answer.setQuestion(question);
			this.answerRepository.save(answer);
			answerList.add(this.answerToDao(answer));
		}

		QuestionDao queDao = new QuestionDao();
		queDao = this.questionToDao(question);
		queDao.setAnswer(answerList);
		return queDao;
	}

	@Override
	public QuestionDao updateQuestion(Integer questionId, QuestionDao questionDao) throws Exception {

		Question question = this.questionRepository.findById(questionId).get();

		Quiz quiz = this.quizRepository.findById(questionDao.getQuiz().getQuizId()).get();

		Boolean flag = quiz.getIsDeleted();
		if (flag == true) {
			System.out.println("Quiz is not present");
			throw new Exception("quiz is not present..!!");
		}

		question.setQueContent(questionDao.getQueContent());
		question.setQuestionMarks(questionDao.getQuestionMarks());
		question.setQuiz(quiz);
		this.questionRepository.save(question);

		List<AnswerDao> answerList = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			Answer answer = this.answerRepository.findById(questionDao.getAnswer().get(i).getAnswerId()).get();
			answer.setAnsContent(questionDao.getAnswer().get(i).getAnsContent());
			answer.setIsCorrect(questionDao.getAnswer().get(i).getIsCorrect());
			answer.setQuestion(question);
			this.answerRepository.save(answer);
			answerList.add(this.answerToDao(answer));
		}

		QuestionDao queDao = new QuestionDao();
		queDao = this.questionToDao(question);
		queDao.setAnswer(answerList);
		return queDao;
	}

	@Override
	public List<QuestionDao> getAllQuestion() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public QuestionDao getQuestionById(Integer questionId) {

		Question question = this.questionRepository.findById(questionId).get();
		List<Answer> answer = this.answerRepository.findByQuestion(question);

		List<AnswerDao> answerDaoList = answer.stream().map(ans -> this.answerToDao(ans)).collect(Collectors.toList());

		QuestionDao questionDao = this.questionToDao(question);
		questionDao.setAnswer(answerDaoList);

		return questionDao;
	}

	// get question by quiz Id
	@Override
	public List<QuestionDao> getQuestionByQuizId(Integer quizId) {
		List<Question> question = this.questionRepository.findByQuizId(quizId);

		List<QuestionDao> questionDaoList = question.stream().map(que -> {
			QuestionDao questionDao = this.questionToDao(que);
			List<Answer> answer = this.answerRepository.findByQuestion(que);

			List<AnswerDao> answerList = new ArrayList<>();
			for (int i = 0; i < 4; i++) {
				AnswerDao answerDao = this.answerToDao(answer.get(i));
				answerList.add(answerDao);
			}

			questionDao.setAnswer(answerList);

			return questionDao;

		}).collect(Collectors.toList());

		return questionDaoList;
	}

	// delete by quiz id
	@Override
	public List<QuestionDao> deleteQuestionByQuizId(Integer quizId) throws Exception {
		Quiz quizData = this.quizRepository.findById(quizId).get();

//		Boolean flag =  quizData.getIsDeleted();
//		if(flag == true) {
//			System.out.println("Quiz is not present..!!");
//			throw new Exception("Quiz is not present..!!");
//		}

		List<Question> question = Arrays.asList();
		if (quizData != null) {
			question = this.questionRepository.findByQuizId(quizId);
			for (int i = 0; i < question.size(); i++) {
				question.get(i).setIsDeleted(true);
				this.questionRepository.save(question.get(i));

				List<Answer> answer = Arrays.asList();
				answer = this.answerRepository.findByQuestion(question.get(i));
				for (int j = 0; j < answer.size(); j++) {
					answer.get(j).setIsDeleted(true);
					this.answerRepository.save(answer.get(j));
				}
			}
		}

		List<QuestionDao> questionDaoList = question.stream().map(que -> this.questionToDao(que))
				.collect(Collectors.toList());

		return questionDaoList;
	}

	// delete by id
	@Override
	public QuestionDao deleteQuestion(Integer questionId) {
		Question questionData = this.questionRepository.findById(questionId).get();
		if (questionData != null) {
			questionData.setIsDeleted(true);
			this.questionRepository.save(questionData);

			List<Answer> answer = Arrays.asList();
			answer = this.answerRepository.findByQuestion(questionData);
			for (int j = 0; j < answer.size(); j++) {
				answer.get(j).setIsDeleted(true);
				this.answerRepository.save(answer.get(j));
			}
		}
		return this.questionToDao(questionData);
	}

	public QuestionDao questionToDao(Question question) {
		QuestionDao questionDao = this.modelMapper.map(question, QuestionDao.class);
		return questionDao;
	}

	public Question daoToQuestion(QuestionDao questionDao) {
		Question question = this.modelMapper.map(questionDao, Question.class);
		return question;
	}

	public AnswerDao answerToDao(Answer answer) {
		AnswerDao answerDao = this.modelMapper.map(answer, AnswerDao.class);
		return answerDao;
	}

	public Answer daoToAnswer(AnswerDao answerDao) {
		Answer answer = this.modelMapper.map(answerDao, Answer.class);
		return answer;
	}

	public QuizDao quizToDao(Quiz quiz) {
		QuizDao quizDao = this.modelMapper.map(quiz, QuizDao.class);

		return quizDao;
	}

	public Quiz daoToQuiz(QuizDao quizDao) {
		Quiz quiz = this.modelMapper.map(quizDao, Quiz.class);
		return quiz;
	}

}
