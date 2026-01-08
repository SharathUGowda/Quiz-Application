package com.sharath.quizApp.Entities;

public class Responses {
	
	private Integer id;
	private String reponse;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getReponse() {
		return reponse;
	}
	public void setReponse(String reponse) {
		this.reponse = reponse;
	}
	public Responses(Integer id, String reponse) {
		super();
		this.id = id;
		this.reponse = reponse;
	}
	
	

}
