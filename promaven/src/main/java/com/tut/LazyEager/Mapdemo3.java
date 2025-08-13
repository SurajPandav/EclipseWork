package com.tut.LazyEager;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;





public class Mapdemo3 {

	public static void main(String [] args)
	{
		 System.out.println( "Hello World!" );
	     Configuration cfg=new Configuration();
	     cfg.configure("hibernate.cfg.xml");
	     SessionFactory factory=cfg.buildSessionFactory();

	     
//	     
//	     //creating question
//	     Questionn q1=new Questionn();
//	     q1.setQuestionId(1212);
//	     q1.setQuestionString("what is java");
//	     
//	     
//	     
//	     //creating answer
//	     Answerr ans1=new Answerr();
//	     ans1.setAnswerId(343);
//	     ans1.setAnswer("java is programming language");
//	     ans1.setQuestionn(q1);    
//	     
//	     //creating answer
//	     Answerr ans2=new Answerr();
//	     ans2.setAnswerId(344);
//	     ans2.setAnswer("API to work with object in java");
//	     ans2.setQuestionn(q1);
//	     
//	     
//	     Answerr ans3=new Answerr();
//	     ans3.setAnswerId(345);
//	     ans3.setAnswer(" object in java");
//	     ans3.setQuestionn(q1);
//	     
//	     
//	     
//	     List<Answerr> list=new ArrayList<Answerr>();
//	     list.add(ans1);
//	     list.add(ans2);
//	     list.add(ans3);
//	     
//	     
//	     q1.setAnswers(list);
//	     
	     Session s=factory.openSession();
	     Transaction tx=s.beginTransaction();
	     
//	     s.save(q1);
//	     s.save(ans1);
//	     s.save(ans2);
//	     s.save(ans3);
	     
	     Questionn  q = (Questionn) s.get(Questionn.class,1212);
	     
	     System.out.println(q.getQuestionId());        //1
	     System.out.println(q.getQuestionString());   //2
	     
	     // in lazy loading it will not load the answers mapped to its particular que 
	     // it will only load when you call it explicitly
	     
	     System.out.println(q.getAnswers());   //3  //here now it will load answers
	     
	     
	     // for eager loading you need only //1 and //2 line it will automatically load answers also
	     //but for lazy you need //3 to load answers
	     //for eager loading you need to add one parameter in question class above list answers after mapped by
	     // you need to write fetch=Fetchtype.EAGER.by default it is Lazy
	     
	     
	     //*IMP* load means it will not create query for answers in lazy loading unless you dont write //3 line
	     // in eager loading it will automatically write answer query without //3 line  but 
	     //but if you want to print answers you need to print //3 in eager loading.
	    
	     tx.commit();
	     s.close();
	     
	     factory.close();

		
		
	}


	
}
