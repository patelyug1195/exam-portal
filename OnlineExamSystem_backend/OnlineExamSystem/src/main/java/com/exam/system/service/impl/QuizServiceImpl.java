package com.exam.system.service.impl;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.exam.system.dao.Email;
import com.exam.system.dao.QuizDao;
import com.exam.system.dao.SubjectDao;
import com.exam.system.entity.Department;
import com.exam.system.entity.Quiz;
import com.exam.system.entity.Student;
import com.exam.system.entity.Subject;
import com.exam.system.entity.Year;
import com.exam.system.repository.AnswerRepository;
import com.exam.system.repository.DepartmentRepository;
import com.exam.system.repository.QuestionRepository;
import com.exam.system.repository.QuizRepository;
import com.exam.system.repository.StudentRepository;
import com.exam.system.repository.SubjectRepository;
import com.exam.system.repository.YearRepository;
import com.exam.system.service.QuizService;

@Service
public class QuizServiceImpl implements QuizService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private QuizRepository quizRepository;

	@Autowired
	private SubjectRepository subjectRepository;

	@Autowired
	private DepartmentRepository departmentRepository;

	@Autowired
	private QuestionServiceImpl questionService;

	@Autowired
	private QuestionRepository questionReository;

	@Autowired
	private AnswerRepository answerRepository;

	@Autowired
	private StudentRepository studentService;

	@Autowired
	private YearRepository yearRepository;

	@Autowired
	private EmailServiceImpl emailService;

	// ===== "Now" ko usi convention mein calculate karta hai jisme startTime/endTime store hote hain =====
	// (App poore jagah wall-clock time ko "UTC" label karke store/display karta hai, real conversion nahi karta.
	//  Isliye "now" ko bhi usi tarike se banana zaroori hai taaki comparison sahi ho.)
	private Timestamp getConventionNow() {
		ZonedDateTime localNow = ZonedDateTime.now(); // server ka local (wall-clock) time
		ZonedDateTime asUtcLabeled = localNow.withZoneSameLocal(ZoneId.of("UTC"));
		return Timestamp.from(asUtcLabeled.toInstant());
	}

	// ===== Email ke liye date ko bina conversion ke, jaisa entered tha waisa hi format karta hai =====
	private String formatForEmail(Timestamp timestamp) {
		if (timestamp == null) {
			return "";
		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
		return sdf.format(timestamp);
	}

	// ===== Helper: computes whether a quiz should be active right now =====
	private boolean computeActive(Timestamp startTime, Timestamp endTime) {
		if (startTime == null || endTime == null) {
			return false;
		}
		Timestamp now = this.getConventionNow();
		return !now.before(startTime) && !now.after(endTime);
	}

	private void sendScheduleEmails(QuizDao quizDao, List<Student> student) {
		System.out.println("SCHEDULE_EMAIL: Preparing to send to " + student.size() + " student(s)");
		for (int j = 0; j < student.size(); j++) {
			final int i = j;
			Thread thread = new Thread(() -> {
				try {
					Email email = new Email();
					email.setSubject("Schedule your " + quizDao.getQuizName() + " quiz");

					email.setMessage("<h2>Hello " + student.get(i).getFirstName() + " "
							+ student.get(i).getLastName() + ",</h2>" + "<h3>Your exam details are below:</h3>"
							+ "<h4>Quiz name: " + quizDao.getQuizName() + "<br>Exam subject: "
							+ quizDao.getSubject().getSubjectName() + "<br>Quiz start time: "
							+ this.formatForEmail(quizDao.getStartTime()) + "<br>Quiz end time: "
							+ this.formatForEmail(quizDao.getEndTime())
							+ "<br><b>Your username: " + student.get(i).getUsername() + "</b></h4>"
							+ "<h3 style=\"color: red;\"> Please Refere the password that was sent to "
							+ "you when you loggedin to the System.</h3>" + "<h4>Link:-"
							+ "<a href=\"http://localhost:4200\">http://localhost:4200</a> </h3><br> "
							+ "<h3 style=\"color: red;\">Please attempt the quiz on time and you won't be able to attempt the quiz after 15min of the quiz start time<h3>");

					email.setTo(student.get(i).getEmail());

					System.out.println("SCHEDULE_EMAIL: Sending to -> " + email.getTo());
					this.emailService.sendEmail(email.getSubject(), email.getMessage(), email.getTo());
					System.out.println("SCHEDULE_EMAIL: Sent successfully to -> " + email.getTo());
				} catch (Exception e) {
					System.out.println("SCHEDULE_EMAIL_ERROR: Failed for student index " + i);
					e.printStackTrace();
				}
			});
			thread.start();
		}
	}

	@Override
	public ResponseEntity<String> addQuiz(QuizDao quizDao) {
		Quiz quizData = this.quizRepository.findByStartDate(quizDao.getStartTime());
		if (quizData != null) {
			return ResponseEntity.status(HttpStatus.FOUND)
					.body("There is a Quiz already scheduled for the given timing so please select another time slot ");
		}

		if (quizData == null) {
			Subject subject = this.subjectRepository.findById(quizDao.getSubject().getSubjectId()).get();
			Quiz quiz = new Quiz();
			quiz = this.daoToQuiz(quizDao);
			quiz.setSubject(subject);

			// Active status ab automatically time ke hisaab se decide hota hai
			quiz.setActive(this.computeActive(quiz.getStartTime(), quiz.getEndTime()));

			this.quizRepository.save(quiz);

			// find student by year id
			Integer yearId = quizDao.getSubject().getYearId();
			System.out.println("SCHEDULE_EMAIL: yearId used to find students = " + yearId);
			List<Student> student = studentService.findByYearId(yearId);
			System.out.println("SCHEDULE_EMAIL: students found = " + student.size());

			// Quiz schedule hote hi hamesha email jaayegi
			this.sendScheduleEmails(quizDao, student);
		}

		String responseMessage = "Quiz Submitted SuccessFully";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	@Override
	public ResponseEntity<String> updateQuiz(Integer quizId, QuizDao quizDao) throws Exception {

		Quiz quiz = this.quizRepository.findById(quizId).get();
		Quiz quizData = this.quizRepository.findByStartDate(quizDao.getStartTime());

		if (quizData != null && quiz.getQuizId() != quizData.getQuizId()) {
			return ResponseEntity.status(HttpStatus.FOUND)
					.body("There is a Quiz already scheduled for the given timing so please select another time slot ");
		}

		if (quizData == null || quiz.getQuizId() == quizData.getQuizId()) {

			Subject subject = this.subjectRepository.findById(quizDao.getSubject().getSubjectId()).get();

			quiz.setQuizName(quizDao.getQuizName());
			quiz.setQuizDesc(quizDao.getQuizDesc());
			quiz.setMaxMarks(quiz.getMaxMarks());
			quiz.setNoOfQue(quizDao.getNoOfQue());
			quiz.setStartTime(quizDao.getStartTime());
			quiz.setEndTime(quizDao.getEndTime());

			// Active status ab automatically time ke hisaab se decide hota hai
			quiz.setActive(this.computeActive(quizDao.getStartTime(), quizDao.getEndTime()));

			quiz.setPassingMarks(quizDao.getPassingMarks());
			quiz.setSubject(subject);

			this.quizRepository.save(quiz);

			// find student by year id
			List<Student> student = studentService.findByYearId(quizDao.getSubject().getYearId());

			// Quiz reschedule hote hi hamesha email jaayegi
			for (int j = 0; j < student.size(); j++) {
				final int i = j;
				Thread thread = new Thread(() -> {
					Email email = new Email();
					email.setSubject("Reschedule your " + quizDao.getQuizName() + " quiz");

					email.setMessage("<h2>Hello " + student.get(i).getFirstName() + " "
							+ student.get(i).getLastName() + ",</h2>" + "<h3>Your exam details are below:</h3>"
							+ "<h4>Quiz name: " + quizDao.getQuizName() + "<br>Exam subject: "
							+ quizDao.getSubject().getSubjectName() + "<br>Quiz start time: "
							+ this.formatForEmail(quizDao.getStartTime()) + "<br>Quiz end time: "
							+ this.formatForEmail(quizDao.getEndTime())
							+ "<br><b>Your username: " + student.get(i).getUsername() + "</b></h4>"
							+ "<h3 style=\"color: red;\"> Please Refere the password that was sent to "
							+ "you when you loggedin to the System.</h3>" + "<h4>Link:-"
							+ "<a href=\"http://localhost:4200\">http://localhost:4200</a> </h3><br> "
							+ "<h3 style=\"color: red;\">Please attempt the quiz on time and you won't be able to attempt the quiz after 15min of the quiz start time<h3>");

					email.setTo(student.get(i).getEmail());

					this.emailService.sendEmail(email.getSubject(), email.getMessage(), email.getTo());
				});
				thread.start();
			}
		}

		String responseMessage = "Quiz Updated SuccessFully";
		JSONObject responseJson = new JSONObject();
		responseJson.put("message", responseMessage);
		return ResponseEntity.ok(responseJson.toString());
	}

	@Override
	public List<QuizDao> getAllQuiz() {
		List<Quiz> quizData = this.quizRepository.findByIsDeletedFalse();
		List<QuizDao> quizDaoList = quizData.stream().map(quiz -> {
			QuizDao quizDao = this.quizToDao(quiz);
			Year year = this.yearRepository.findById(quiz.getSubject().getYearId()).get();
			quizDao.setYear(year.getYear());
			return quizDao;
		}).collect(Collectors.toList());
		return quizDaoList;
	}

	// get by Id
	@Override
	public QuizDao getQuiz(Integer quizId) throws Exception {

		Quiz quiz = this.quizRepository.findByQuizId(quizId);
		Year year = this.yearRepository.findById(quiz.getSubject().getYearId()).get();
		QuizDao quizDao = new QuizDao();
		quizDao = this.quizToDao(quiz);
		quizDao.setYear(year.getYear());

		return quizDao;
	}

	// delete by Id
	@Override
	public QuizDao deleteQuiz(Integer quizId) throws Exception {
		Quiz quizData = this.quizRepository.findById(quizId).get();
		if (quizData != null) {
			this.questionService.deleteQuestionByQuizId(quizId);
			quizData.setIsDeleted(true);
			this.quizRepository.save(quizData);

			// find student by year id
			List<Student> student = studentService.findByYearId(quizData.getSubject().getYearId());

			// Quiz delete hote hi hamesha email jaayegi
			for (int j = 0; j < student.size(); j++) {
				final int i = j;
				Thread thread = new Thread(() -> {
					Email email = new Email();
					email.setSubject("Postponed your " + quizData.getQuizName() + " quiz");

					email.setMessage("<h2>Hello " + student.get(i).getFirstName() + " "
							+ student.get(i).getLastName() + ",</h2>" + "<p>Your " + quizData.getQuizName()
							+ "quiz, subject " + quizData.getSubject().getSubjectName() + " has been cancelled, you will"
							+ "receive a mail regarding the new quiz.</p>");

					email.setTo(student.get(i).getEmail());

					this.emailService.sendEmail(email.getSubject(), email.getMessage(), email.getTo());
				});
				thread.start();
			}
		}
		return this.quizToDao(quizData);
	}

	// get Quiz By Subject Id
	@Override
	public List<QuizDao> getQuizBySubjectId(Integer subjectId) {

		List<Quiz> quiz = this.quizRepository.findBySubjectId(subjectId);
		List<QuizDao> quizDaoList = quiz.stream().map(quizData -> {
			QuizDao quizDao = this.quizToDao(quizData);
			Year year = this.yearRepository.findById(quizData.getSubject().getYearId()).get();
			quizDao.setYear(year.getYear());
			return quizDao;
		}).collect(Collectors.toList());

		return quizDaoList;
	}

	// delete quiz by subjectId
	@Override
	public List<QuizDao> deleteQuizBySubjectId(Integer subjectId) throws Exception {
		List<Quiz> quiz = Arrays.asList();
		if (quiz != null) {
			quiz = quizRepository.findBySubjectId(subjectId);
			for (int i = 0; i < quiz.size(); i++) {
				this.questionService.deleteQuestionByQuizId(quiz.get(i).getQuizId());
				quiz.get(i).setIsDeleted(true);
				this.quizRepository.save(quiz.get(i));
			}
		}
		List<QuizDao> quizDao = quiz.stream().map(q -> this.quizToDao(q)).collect(Collectors.toList());

		return quizDao;
	}

	// get by subject id and active
	@Override
	public List<QuizDao> getQuizBySubjectIdAndActive(Integer subjectId) {
		List<Quiz> quizList = this.quizRepository.findBySubjectIdAndActive(subjectId);
		List<QuizDao> quizDao = quizList.stream().map(quiz -> this.quizToDao(quiz)).collect(Collectors.toList());
		return quizDao;
	}

	// get quiz by yearId student side view
	@Override
	public List<QuizDao> getQuizByYearId(Integer yearId) {

		Timestamp now = this.getConventionNow();
		Timestamp startTime = new Timestamp(now.getTime() - 4 * 60 * 60 * 1000);
		Timestamp endTime = new Timestamp(now.getTime() + 5L * 24 * 60 * 60 * 1000);

		List<Subject> subject = this.subjectRepository.findByYearId(yearId);

		List<QuizDao> quizDaoList = new ArrayList<>();
		for (int i = 0; i < subject.size(); i++) {

			List<Quiz> quizList = this.quizRepository.findBySubjectIdAndDateWise(subject.get(i).getSubjectId(),
					startTime, endTime);
			List<QuizDao> quizDao = quizList.stream().map(quiz -> this.quizToDao(quiz)).collect(Collectors.toList());
			quizDaoList.addAll(quizDao);

		}
		return quizDaoList;
	}

	// delete quiz by department id
	@Override
	public List<QuizDao> deleteQuizByDeprtmentId(Integer departmentId) throws Exception {
		Department department = this.departmentRepository.findById(departmentId).get();

		List<Quiz> quizList = Arrays.asList();
		if (department != null) {
			quizList = this.quizRepository.findByDepartmentId(departmentId);
			for (int i = 0; i < quizList.size(); i++) {
				this.questionService.deleteQuestionByQuizId(quizList.get(i).getQuizId());
				quizList.get(i).setIsDeleted(true);
				this.quizRepository.save(quizList.get(i));
			}
		}
		List<QuizDao> quizDaoList = quizList.stream().map(q -> this.quizToDao(q)).collect(Collectors.toList());

		return quizDaoList;
	}

	// delete quiz by year id
	@Override
	public List<QuizDao> deleteQuizByYearId(Integer yearId) throws Exception {
		Year year = this.yearRepository.findById(yearId).get();
		List<Quiz> quizList = Arrays.asList();
		if (year != null) {
			quizList = this.quizRepository.findByYearId(yearId);
			for (int i = 0; i < quizList.size(); i++) {
				this.questionService.deleteQuestionByQuizId(quizList.get(i).getQuizId());
				quizList.get(i).setIsDeleted(true);
				this.quizRepository.save(quizList.get(i));
			}
		}
		List<QuizDao> quizDaoList = quizList.stream().map(q -> this.quizToDao(q)).collect(Collectors.toList());

		return quizDaoList;
	}

	// get by dateWise
	@Override
	public List<QuizDao> getDateWise() {
		Date startDate = new Date(System.currentTimeMillis());
		Date endDate = new Date(System.currentTimeMillis() + 15 * 24 * 60 * 60 * 1000);

		Timestamp startTime = new Timestamp(startDate.getTime());
		Timestamp endTime = new Timestamp(endDate.getTime());
		List<Quiz> quizList = this.quizRepository.findBetweenDate(startTime, endTime);

		List<QuizDao> quizDaoList = quizList.stream().map(quiz -> {
			QuizDao quizDao = this.quizToDao(quiz);
			Year year = this.yearRepository.findById(quiz.getSubject().getYearId()).get();
			quizDao.setYear(year.getYear());
			return quizDao;

		}).collect(Collectors.toList());

		return quizDaoList;
	}

	// count quiz
	@Override
	public Integer countQuiz() {
		Integer countQuiz = this.quizRepository.countQuiz();
		return countQuiz;
	}

	// ===== Har 1 minute mein saare quizzes ka active status auto-refresh karta hai,
	// aur jab koi quiz "start" hota hai (false->true transition), reminder email bhejta hai =====
	@Scheduled(fixedRate = 60000)
	public void refreshActiveStatuses() {
		List<Quiz> allQuizzes = this.quizRepository.findByIsDeletedFalse();
		for (Quiz quiz : allQuizzes) {
			boolean wasActive = quiz.getActive() != null && quiz.getActive();
			boolean shouldBeActive = this.computeActive(quiz.getStartTime(), quiz.getEndTime());

			if (quiz.getActive() == null || quiz.getActive() != shouldBeActive) {
				quiz.setActive(shouldBeActive);
				this.quizRepository.save(quiz);

				// Quiz abhi-abhi start hua (false -> true) -> reminder email bhejo
				if (!wasActive && shouldBeActive) {
					this.sendStartReminderEmails(quiz);
				}
			}
		}
	}

	private void sendStartReminderEmails(Quiz quiz) {
		try {
			List<Student> student = studentService.findByYearId(quiz.getSubject().getYearId());
			for (int j = 0; j < student.size(); j++) {
				final int i = j;
				Thread thread = new Thread(() -> {
					Email email = new Email();
					email.setSubject("Your " + quiz.getQuizName() + " quiz has started now!");

					email.setMessage("<h2>Hello " + student.get(i).getFirstName() + " "
							+ student.get(i).getLastName() + ",</h2>"
							+ "<h3 style=\"color: green;\">Your " + quiz.getQuizName() + " quiz (Subject: "
							+ quiz.getSubject().getSubjectName() + ") has started now!</h3>"
							+ "<h4>Quiz end time: " + this.formatForEmail(quiz.getEndTime()) + "</h4>"
							+ "<h4>Link:- <a href=\"http://localhost:4200\">http://localhost:4200</a></h4>"
							+ "<h3 style=\"color: red;\">Please attempt it now, you won't be able to attempt the quiz after 15min of the quiz start time</h3>");

					email.setTo(student.get(i).getEmail());

					this.emailService.sendEmail(email.getSubject(), email.getMessage(), email.getTo());
				});
				thread.start();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public QuizDao quizToDao(Quiz quiz) {
		QuizDao quizDao = this.modelMapper.map(quiz, QuizDao.class);

		return quizDao;
	}

	public Quiz daoToQuiz(QuizDao quizDao) {
		Quiz quiz = this.modelMapper.map(quizDao, Quiz.class);
		return quiz;
	}

	public Subject daoToSubject(SubjectDao subjectDao) {
		Subject subject = this.modelMapper.map(subjectDao, Subject.class);
		return subject;
	}

	public SubjectDao subjectToDao(Subject subject) {
		SubjectDao subjectDao = this.modelMapper.map(subject, SubjectDao.class);
		return subjectDao;
	}

}/// quui servie impl