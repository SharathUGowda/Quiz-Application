package com.sharath.quizApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sharath.quizApp.Entities.Question;
import com.sharath.quizApp.Entities.QuestionWrapper;
import com.sharath.quizApp.Entities.Quiz;
import com.sharath.quizApp.Entities.Responses;
import com.sharath.quizApp.dao.QuestionDAO;
import com.sharath.quizApp.dao.QuizDao;

@Service
public class QuizService {
	
	@Autowired
	public QuizDao quizdao;
	
	@Autowired
	public QuestionDAO questiondao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		List<Question> question=questiondao.findRandomQuestionFromCategory(category, numQ);
		
		Quiz quiz=new Quiz();
		quiz.setTitle(title);
		quiz.setQuestion(question);
		quizdao.save(quiz);
		
		return new ResponseEntity<>("Sucess", HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
	    Optional<Quiz> quiz= quizdao.findById(id);
	    List<Question> questionFromDB= quiz.get().getQuestion();
	    List<QuestionWrapper> questionForUser=new ArrayList<>();
	    
	    
		for(Question q : questionFromDB) {
	    	QuestionWrapper wq=new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOptiona1(), q.getOption2(), q.getOption3(), q.getOption4());
	    	questionForUser.add(wq);
	    }
	    
	    
	    return new ResponseEntity<>(questionForUser, HttpStatus.OK);
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Responses> response) {
		Quiz quiz= quizdao.findById(id).get();
		List<Question> question=quiz.getQuestion();
		
		int right=0;
		int i=0;
		for(Responses rep: response) {
			if(rep.getReponse().equals(question.get(i).getRigthAnswer()))
				right++;
			
			i++;
		}
		
		
		return new ResponseEntity<>(right, HttpStatus.OK);
	}

	

}
