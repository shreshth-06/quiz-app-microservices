package com.sea.main.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.sea.main.entitymodel.QuestionsWrapper;
import com.sea.main.entitymodel.Response;


@FeignClient(name = "question-service") //FeignClient (service name as shown in the Eureka Server)
public interface QuizInterface 
{

// generate questions IDs based on category and limit provided by client in URL :
		@GetMapping("/questions/generate")
		public ResponseEntity<List<Integer>> getQuestionIdForQuiz(@RequestParam String category, @RequestParam Integer numQ);
		
		
// get questions based on IDs passed in request body (JSOn and not URL) from client
		@PostMapping("/questions/getQuestions")
		public ResponseEntity<List<QuestionsWrapper>> getQuestionsFromId(@RequestBody List<Integer> ids);
		
		
// get score based on the IDs and Responses(Answers) passed by client in request body (in JSON) :
		@PostMapping("/questions/submit")
		public ResponseEntity<Integer> getScoreFromResponse(@RequestBody List<Response> responses);
	
}

















