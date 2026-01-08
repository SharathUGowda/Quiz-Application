package com.sharath.quizApp.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Question {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Integer id;
	private String questionTitle;
	private String optiona1;
	private String option2;
	private String option3;
	private String option4;
	private String rigthAnswer;
	private String diffcultlevel;
	private String category;
	
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getQuestionTitle() {
		return questionTitle;
	}
	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}
	public String getOptiona1() {
		return optiona1;
	}
	public void setOptiona1(String optiona1) {
		this.optiona1 = optiona1;
	}
	public String getOption2() {
		return option2;
	}
	public void setOption2(String option2) {
		this.option2 = option2;
	}
	public String getOption3() {
		return option3;
	}
	public void setOption3(String option3) {
		this.option3 = option3;
	}
	public String getOption4() {
		return option4;
	}
	public void setOption4(String option4) {
		this.option4 = option4;
	}
	public String getRigthAnswer() {
		return rigthAnswer;
	}
	public void setRigthAnswer(String rigthAnswer) {
		this.rigthAnswer = rigthAnswer;
	}
	public String getDiffcultlevel() {
		return diffcultlevel;
	}
	public void setDiffcultlevel(String diffcultlevel) {
		this.diffcultlevel = diffcultlevel;
	}
	@Override
	public String toString() {
		return "Question [id=" + id + ", questionTitle=" + questionTitle + ", optiona1=" + optiona1 + ", option2="
				+ option2 + ", option3=" + option3 + ", option4=" + option4 + ", rigthAnswer=" + rigthAnswer
				+ ", diffcultlevel=" + diffcultlevel + ", category=" + category + "]";
	}
	
	

}
