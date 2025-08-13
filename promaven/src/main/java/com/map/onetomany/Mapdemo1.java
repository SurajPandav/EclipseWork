package com.map.onetomany;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.map.Answer;
import com.map.Question;

import jakarta.transaction.Transaction;

public class Mapdemo1 {
	
	public static void main(String [] args)
	{
		 System.out.println( "Hello World!" );
	     Configuration cfg=new Configuration();
	     cfg.configure("com/map/onetomany/hibernate.cfg2.xml");
	     SessionFactory factory=cfg.buildSessionFactory();

	     //creating question
	     Questionn q1=new Questionn();
	     q1.setQuestionId(1212);
	     q1.setQuestionString("what is java");
	     
	     
	     
	     //creating answer
	     Answerr ans1=new Answerr();
	     ans1.setAnswerId(343);
	     ans1.setAnswer("java is programming language");
	     ans1.setQuestion(q1);   
	     
	     //creating answer
	     Answerr ans2=new Answerr();
	     ans2.setAnswerId(344);
	     ans2.setAnswer("API to work with object in java");
	     ans2.setQuestion(q1);
	     
	     
	     Answerr ans3=new Answerr();
	     ans3.setAnswerId(345);
	     ans3.setAnswer(" object in java");
	     ans3.setQuestion(q1);
	     
	     
	     
	     List<Answerr> list=new ArrayList<Answerr>();
	     list.add(ans1);
	     list.add(ans2);
	     list.add(ans3);
	     
	     
	     q1.setAnswers(list);
	     
	     Session s=factory.openSession();
	     org.hibernate.Transaction tx=s.beginTransaction();
	     
	     s.persist(q1);
	     s.persist(ans1);
	     s.persist(ans2);
	     s.persist(ans3);
	     
	    
	     tx.commit();
	     
	     Questionn qu=(Questionn) s.get(Questionn.class, 1212);
	     System.out.println(qu.getQuestionString());
	     
	     for(Answerr a : qu.getAnswers()) {
	    	  System.out.println(a.getAnswer());
	     }
	     s.close();
	     
	     factory.close();

		
		
	}


}
