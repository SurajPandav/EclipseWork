package com.cascade.l10;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.map.onetomany.Answerr;
import com.map.onetomany.Questionn;

public class CascadeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println( "Hello World!" );
	     Configuration cfg=new Configuration();
	     cfg.configure("com/map/onetomany/hibernate.cfg2.xml");
	     SessionFactory factory=cfg.buildSessionFactory();

	     //creating question
	     Questionn q1=new Questionn();
	     q1.setQuestionId(666);
	     q1.setQuestionString("what is Swing");
	     
	     
	     
	     //creating answer
	     Answerr ans1=new Answerr();
	     ans1.setAnswerId(100);
	     ans1.setAnswer("Used for developement");
	     ans1.setQuestion(q1);   
	     
	     //creating answer
	     Answerr ans2=new Answerr();
	     ans2.setAnswerId(101);
	     ans2.setAnswer("very easy");
	     ans2.setQuestion(q1);
	     
	     
	     Answerr ans3=new Answerr();
	     ans3.setAnswerId(102);
	     ans3.setAnswer(" userfriendly");
	     ans3.setQuestion(q1);
	     
	     
	     
	     List<Answerr> list=new ArrayList<Answerr>();
	     list.add(ans1);
	     list.add(ans2);
	     list.add(ans3);
	     
	     q1.setAnswers(list);
	     
	     Session s=factory.openSession();
	     Transaction tx=s.beginTransaction();
	     
	     
	       
	    
	   
	     
	     s.persist(q1);
	     
//	     s.persist(ans1);    to avoid this step you need to use cascade
//	     s.persist(ans2);     refer com.map.onetomany Questionn.java file wher we have used cascade
//	     s.persist(ans3);
	     tx.commit(); 
 s.close();
	     
	     factory.close();
	}

}
