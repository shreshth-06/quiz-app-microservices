package com.sea.main.question.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sea.main.question.daorepository.QuestionsRepoDAO;
import com.sea.main.question.entitymodel.Questions;
import com.sea.main.question.entitymodel.QuestionsWrapper;
import com.sea.main.question.entitymodel.Response;

@Service
public class QuestionService {

	@Autowired
	QuestionsRepoDAO questionRepo;

	public ResponseEntity<List<Questions>> getAllQuestions() {
		try 
		{
			return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			System.out.println("::: CUSTOM ERROR OCCURRED : getAllQuestions ::: ");
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

	}

	public ResponseEntity<List<Questions>> findMcqByCategory(String category) {
		try 
		{
			return new ResponseEntity<>(questionRepo.findByCategory(category), HttpStatus.OK);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			System.out.println("::: CUSTOM ERROR OCCURRED : findMcqByCategory ::: ");
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<String> addQuestions(Questions questions) {
		
		try {
			questionRepo.save(questions);
			return new ResponseEntity<>("success", HttpStatus.CREATED);
		}
		catch(Exception e)   
		{
			e.printStackTrace();
			System.out.println("::: CUSTOM ERROR OCCURRED : addQuestions ::: ");
		}
		
		return new ResponseEntity<>("failed", HttpStatus.BAD_REQUEST);
		
	}

	public ResponseEntity<List<Integer>> getQuestionsId(String category, Integer numQ)
	{
		List<Integer> questionsId = questionRepo.findRandomQuestionsByCategory(category, numQ);
		
		return new ResponseEntity<>(questionsId, HttpStatus.OK);
	}

	public ResponseEntity<List<QuestionsWrapper>> getQuestionsFromId(List<Integer> ids)
	{
	  
		List<QuestionsWrapper> wrapper = new ArrayList<>();
		
		List<Questions> questionsFromDb = questionRepo.findAllById(ids);
		
		for(Questions q : questionsFromDb)
		{
			QuestionsWrapper w = new QuestionsWrapper();
			
			w.setId(q.getId());
			
			w.setQuestionTitle(q.getQuestionTitle());
			
			w.setOption1(q.getOption1());
			w.setOption2(q.getOption2());
			w.setOption3(q.getOption3());
			w.setOption4(q.getOption4());
			
			wrapper.add(w);
		}
		
		
		
		
		return new ResponseEntity<>(wrapper, HttpStatus.OK);
	}

	public ResponseEntity<Integer> getScore(List<Response> responses) 
	{
		int score = 0;
		
		for(Response r : responses)
		{
			Questions q = questionRepo.findById(r.getId()).get();
			
			if(r.getResponse().equals(q.getRightAnswer()))
			{
				score++;
			}
			
		}
		
		return new ResponseEntity<Integer>(score, HttpStatus.OK);
	}
  
	
	  
	
	
}
