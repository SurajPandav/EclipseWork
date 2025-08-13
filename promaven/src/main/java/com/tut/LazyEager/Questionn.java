package com.tut.LazyEager;

import java.util.List;

import com.map.onetomany.Answerr;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


	@Entity
	public class Questionn {

		@Id
		private int questionId;
		private String questionString;
		
		
		@OneToMany(mappedBy = "questionn",fetch=FetchType.EAGER)
		private List<Answerr> answers; 

		public int getQuestionId() {
			return questionId;
		}

		public void setQuestionId(int questionId) {
			this.questionId = questionId;
		}

		public String getQuestionString() {
			return questionString;
		}

		public void setQuestionString(String questionString) {
			this.questionString = questionString;
		}

		

		public List<Answerr> getAnswers() {
			return answers;
		}

		public void setAnswers(List<Answerr> answers) {
			this.answers = answers;
		}
		
		

		public Questionn(int questionId, String questionString, List<Answerr> answers) {
			super();
			this.questionId = questionId;
			this.questionString = questionString;
			this.answers = answers;
		}

		public Questionn() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		
	}


