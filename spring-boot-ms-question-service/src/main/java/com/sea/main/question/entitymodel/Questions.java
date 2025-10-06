package com.sea.main.question.entitymodel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Default constructor
@AllArgsConstructor // All-args constructor
@Entity
public class Questions {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private int id; // Primary Key                      
	 private String category;
	 private String difficultyLevel;
	 private String questionTitle;
	 private String option1;
	 private String option2;
	 private String option3;
	 private String option4;
	 private String rightAnswer;
	

}
