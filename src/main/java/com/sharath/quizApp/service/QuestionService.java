package com.sharath.quizApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sharath.quizApp.Entities.Question;
import com.sharath.quizApp.dao.QuestionDAO;

import jakarta.persistence.EntityNotFoundException;

@Service
public class QuestionService {
	
	@Autowired
	public QuestionDAO questiondao;

	public List<Question> getAllQuestion() {
		// TODO Auto-generated method stub
		return questiondao.findAll();
	}

	public String save(Question question) {
		 questiondao.save(question);
		 return "success";
	}

	public List<Question> getByCategory(String category) {
		// TODO Auto-generated method stub
		return questiondao.findByCategory(category);
	}
	
	public ResponseEntity<Question> upadteByQuestion(Question question, int id) {
		try {
		Question qutions=questiondao.findById(id).orElseThrow(() -> new EntityNotFoundException("Question not found:" +id));
		
//		qutions.setId(qutions.getId());
		qutions.setQuestionTitle(qutions.getQuestionTitle());
		qutions.setOptiona1(qutions.getOptiona1());
		qutions.setOption2(qutions.getOption2());
		qutions.setOption3(qutions.getOption3());
		qutions.setOption4(qutions.getOption4());
		qutions.setRigthAnswer(qutions.getRigthAnswer());
		qutions.setDiffcultlevel(qutions.getDiffcultlevel());
		qutions.setCategory(qutions.getCategory());
		
		return new ResponseEntity<>(questiondao.save(qutions), HttpStatus.OK);
		}catch(EntityNotFoundException e) {
			e.printStackTrace();
		}
		
		return new ResponseEntity(new ArrayList<>(), HttpStatus.BAD_REQUEST);
		
	}

	public void deleteById(int id) {
		questiondao.deleteById(id);
		
	}

}
