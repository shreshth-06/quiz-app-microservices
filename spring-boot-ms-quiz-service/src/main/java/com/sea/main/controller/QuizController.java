package com.sea.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sea.main.entitymodel.QuestionsWrapper;
import com.sea.main.entitymodel.QuizDto;
import com.sea.main.entitymodel.Response;
import com.sea.main.services.QuizService;


@RestController
@RequestMapping("/quiz")
public class QuizController {

	@Autowired
	private QuizService quizService;

	@PostMapping("/create")
	public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto)
	{
		return quizService.createQuiz(quizDto.getCategory(), quizDto.getNumQ(), quizDto.getTitle());

	}

	@GetMapping("/get/{id}")
	public ResponseEntity<List<QuestionsWrapper>> getQuiz(@PathVariable Integer id) {
		return quizService.getQuizQuestions(id);

	}

	@PostMapping("/submit")

	public ResponseEntity<Integer> submitQuiz(@RequestBody List<Response> responses) {
		return quizService.calculateResponse(responses);

		/*
		 * Test Data
		 * 
		 * [ { "id": 21, "response": "Routing requests to appropriate services" }, {
		 * "id": 19, "response": "Circuit Breaker"
		 * 
		 * }, { "id": 2, "response": "Circuit Breaker Pattern" }, { "id": 17,
		 * "response": "HTTP" }, { "id": 18, "response": "Routing & Authentication } ]
		 */

	}
	
}
 