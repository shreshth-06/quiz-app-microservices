package com.sea.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.sea.main.daorepository.QuizDaoRepo;
import com.sea.main.entitymodel.QuestionsWrapper;
import com.sea.main.entitymodel.Quiz;
import com.sea.main.entitymodel.Response;
import com.sea.main.feign.QuizInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
public class QuizService {
	
	@Autowired
	QuizDaoRepo quizRepo;

	@Autowired
	QuizInterface quizInterface;
	
	public ResponseEntity<String> createQuiz(String category, int numQ, String title) 
	{

		
	// Here, we want to get Questions from the question-service.
	// To do that, we need to use "-- RestTemplate --".
	// But for that we need to provide the IP addresses, Port number and a lot of other things.
	
	// But there is a shortcut way : FEIGN
		
		
		List<Integer> quesId = quizInterface.getQuestionIdForQuiz(category, numQ).getBody();
		
		Quiz quiz = new Quiz();
		
		quiz.setTitle(title);
		quiz.setQuestionIds(quesId);
		
		quizRepo.save(quiz);
		
		

		
		return new ResponseEntity<>("success", HttpStatus.CREATED);
	}


	public ResponseEntity<List<QuestionsWrapper>> getQuizQuestions(Integer id) 
	{
		
		Quiz quiz = quizRepo.findById(id).get();
		
		List<Integer> quizIds = quiz.getQuestionIds();
		
		ResponseEntity<List<QuestionsWrapper>> questionsFromDb =  quizInterface.getQuestionsFromId(quizIds);
	
		
		return new ResponseEntity(questionsFromDb, HttpStatus.OK);
		  
		
	}


	public ResponseEntity<Integer> calculateResponse(List<Response> responses)
	{
		
		ResponseEntity<Integer> right =  quizInterface.getScoreFromResponse(responses);
		
		return right;
	}

}
 

