package com.sea.main.daorepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sea.main.entitymodel.Quiz;

public interface QuizDaoRepo extends JpaRepository<Quiz, Integer> 
{

}
