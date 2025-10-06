package com.sea.main.question.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sea.main.question.entitymodel.Questions;
import com.sea.main.question.entitymodel.QuestionsWrapper;
import com.sea.main.question.entitymodel.Response;
import com.sea.main.question.service.QuestionService;


@RestController
@RequestMapping("/questions")
public class QuestionsController {
	
	@Autowired
	QuestionService quesService;
	
	@Autowired
	Environment environment;
	
	
	@GetMapping("/all")
	public ResponseEntity<List<Questions>> getAllQuestions() 
	{
		return quesService.getAllQuestions();
	}
	
	
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Questions>> getAllQuestionsByCategory(@PathVariable String category) 
	{
		return quesService.findMcqByCategory(category);
	}
	
	
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestions(@RequestBody Questions questions) 
	{
		return quesService.addQuestions(questions);
	}  
	
	// generate questions IDs based on category and limit provided by client in URL :
	@GetMapping("/generate") // QUIZ SERVICE IS USING THIS
	public ResponseEntity<List<Integer>> getQuestionIdForQuiz(@RequestParam String category, @RequestParam Integer numQ)
	{
		return quesService.getQuestionsId(category, numQ); 
	}
	
	
	// get questions based on IDs passed in request body (JSOn and not URL) from client
	
	@PostMapping("/getQuestions") // QUIZ SERVICE IS USING THIS
	public ResponseEntity<List<QuestionsWrapper>> getQuestionsFromId(@RequestBody List<Integer> ids)
	{ 
		
		System.out.println(" INSTANCE PORT IN USE :::: " + environment.getProperty("local.server.port"));
		
		return quesService.getQuestionsFromId(ids);
	}
	
	
	// get score based on the IDs and Responses(Answers) passed by client in request body (in JSON) :
	
	@PostMapping("/submit") // QUIZ SERVICE IS USING THIS
	public ResponseEntity<Integer> getScoreFromResponse(@RequestBody List<Response> responses)
	{
		return quesService.getScore(responses);
	}
	
	

} 








 