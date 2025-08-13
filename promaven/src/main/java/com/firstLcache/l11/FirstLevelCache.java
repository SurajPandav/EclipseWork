package com.firstLcache.l11;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tut.Student;

public class FirstLevelCache {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println( "Hello World!" );
         Configuration cfg=new Configuration();
         cfg.configure("/com/tut/hibernate.cfg.xml");
         SessionFactory factory=cfg.buildSessionFactory();
         Session session= factory.openSession();
         
         //first level cache is bydefault comes with session obj
         //when you request any obj from database first time,then that object will be saved in the hibernate cache
         //for the first time it will hit the query to database
         //but when you request same obj second or repetedaly it will get it from cache only
         //it will not /query will not heat database again
         //it is for the current session only i.e until or under the session.close() method
         Student student=session.get(Student.class, 148);
         
         System.out.println(student);
         
         Student student1=session.get(Student.class, 148);
         System.out.println(student1);
         session.close();
	}

}
