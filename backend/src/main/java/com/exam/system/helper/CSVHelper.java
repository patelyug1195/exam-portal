package com.exam.system.helper;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.QuoteMode;

import com.exam.system.entity.StudentQuiz;

public class CSVHelper {
	
	 public static ByteArrayInputStream dataToCSV(List<StudentQuiz> studentQuizes) {
		 
		    final String[] headers = {"No.", "Student Name", "Username", "Quiz Name", "Quiz Start Time", "Quiz End Time", "No. of Questions Attempted", "Total No. of Questions", "No. of Correct Answers", "Obtained Marks", "Max Marks", "Passing Marks", "Result Status"};
		    final CSVFormat format = CSVFormat.DEFAULT.withQuoteMode(QuoteMode.MINIMAL).withDelimiter(',').withHeader(headers);

		    try (ByteArrayOutputStream out = new ByteArrayOutputStream();
		        CSVPrinter csvPrinter = new CSVPrinter(new PrintWriter(out), format);) {
		    	
		    	// Print the data rows to the CSV file
		    	int i = 1;
		      for (StudentQuiz studentQuiz : studentQuizes) {
		    	  
		        List<String> data = Arrays.asList(
		              String.valueOf(i++),
		              studentQuiz.getStudent().getFirstName() +" "+ studentQuiz.getStudent().getLastName(),
		              studentQuiz.getStudent().getUsername(),
		              studentQuiz.getQuiz().getQuizName(),
		              String.valueOf(studentQuiz.getQuizStarttime()),
		              String.valueOf(studentQuiz.getQuizEndtime()),
		              String.valueOf(studentQuiz.getNoOfQuestionAttempt()),
		              String.valueOf(studentQuiz.getQuiz().getNoOfQue()),
		              String.valueOf(studentQuiz.getNoOfAnswerCorrect()),
		              String.valueOf(studentQuiz.getObtainMarks()),
		              String.valueOf(studentQuiz.getQuiz().getMaxMarks()),
		              String.valueOf(studentQuiz.getQuiz().getPassingMarks()),
		              studentQuiz.getResultStatus()
		            );

		        csvPrinter.printRecord(data);
		      }

		      csvPrinter.flush();
		      return new ByteArrayInputStream(out.toByteArray());
		    } catch (IOException e) {
		      throw new RuntimeException("fail to import data to CSV file: " + e.getMessage());
		    }
		  }
}
