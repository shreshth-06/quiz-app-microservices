package com.sea.main.question.daorepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sea.main.question.entitymodel.Questions;

@Repository
public interface QuestionsRepoDAO extends JpaRepository<Questions, Integer>
{

	List<Questions> findByCategory(String category);
	
	
	@Query(value = "SELECT q.id FROM questions q WHERE q.category = ?1 ORDER BY RAND() LIMIT 3", nativeQuery = true)
	
	List<Integer> findRandomQuestionsByCategory(String category, int numQ);
	
}
