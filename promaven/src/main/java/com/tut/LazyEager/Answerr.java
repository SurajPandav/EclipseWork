package com.tut.LazyEager;

import com.map.onetomany.Questionn;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;



	@Entity
	public class Answerr {
		
		@Id
		private int answerId;
		private String answer;
		
		
		@ManyToOne   
		private Questionn question;


		public int getAnswerId() {
			return answerId;
		}


		public void setAnswerId(int answerId) {
			this.answerId = answerId;
		}


		public String getAnswer() {
			return answer;
		}


		public void setAnswer(String answer) {
			this.answer = answer;
		}


		public Questionn getQuestion() {
			return question;
		}


		public void setQuestion(Questionn question) {
			this.question = question;
		}


		public Answerr(int answerId, String answer, Questionn question) {
			super();
			this.answerId = answerId;
			this.answer = answer;
			this.question = question;
		}


		public Answerr() {
			super();
			// TODO Auto-generated constructor stub
		}

		
		
	}


