package com.sharath.quizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharath.quizApp.Entities.Question;
import com.sharath.quizApp.service.QuestionService;

@RestController
@RequestMapping("question")
public class questionController {
	
	@Autowired
	public QuestionService questionService;
	
	@PostMapping("create")
	public String createQuestion(@RequestBody Question question) {
		return questionService.save(question);
	}
	
	@GetMapping("Question")
	public List<Question> getAllQuestion() {
		return questionService.getAllQuestion();
	}
	
	@GetMapping("category/{category}")
	public List<Question> getByCategory(@PathVariable String category) {
		return questionService.getByCategory(category);
	}
	
	@PutMapping("updateQA/{id}")
	public ResponseEntity<Question> updateByQuestion(@RequestBody Question question, @PathVariable int id) {
		 return questionService.upadteByQuestion(question, id);
	}
	
	@DeleteMapping("delete/{id}")
	public void deleteByQuestion(@PathVariable int id) {
		questionService.deleteById(id);
	}

}
