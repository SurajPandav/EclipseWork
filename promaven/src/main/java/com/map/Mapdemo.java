package com.map;




import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class Mapdemo {
public static void main(String [] args)
{
	 System.out.println( "Hello World!" );
     Configuration cfg=new Configuration();
     cfg.configure("/com/map/hibernate.cfg1.xml");
     SessionFactory factory=cfg.buildSessionFactory();

     //creating question
     Question q1=new Question();
     q1.setQuestionId(1212);
     q1.setQuestionString("what is java");
     
     
     
     
     //creating answer
     Answer ans1=new Answer();
     ans1.setAnswerId(343);
     ans1.setAnswer("java is programming language");
     ans1.setQuestion(q1);   //we have done bidirectional one to one mapping i.e it will create answerid column in question table and question id column in answer table
     q1.setAnswer(ans1);     // we can create unidirectional by deteting question object in answer class.
                             // refer youtube one to one mapping video by learn code with Durgesh 
     
     
   //creating question
     Question q2=new Question();
     q2.setQuestionId(1213);
     q2.setQuestionString("what is collection ");
     
     
     
     //creating answer
     Answer ans2=new Answer();
     ans2.setAnswerId(242);
     ans2.setAnswer("API to work with object in java");
     ans2.setQuestion(q2);
     q2.setAnswer(ans2);
     
     
     Session s=factory.openSession();
     Transaction tx=s.beginTransaction();
     
     s.persist(q1);
     s.persist(q2);
     s.persist(ans1);
     s.persist(ans2);
     
     tx.commit();
     
     Question qu=(Question) s.get(Question.class, 1212);
     System.out.println(qu.getQuestionString());
     System.out.println(qu.getAnswer().getAnswer());
     
     s.close();
     
     factory.close();

	
	
}
	
}
