package com.secondLcache.l12;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tut.Student;

import net.sf.ehcache.hibernate.EhCacheRegionFactory;





public class SecondLevelCache {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cfg = new Configuration();
		cfg.configure("/com/tut/hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();


		
		
		//second level caching is associated with factory obj so it will create cache for entire application
		//if you request same obj in different session it wont heat query to database second time 
		//it will fetch it from cache only
		//but for this you need to manually activate second level caching by using annotation and adding dependencies in pom.xml file
		//refer student class in com.tut package for annotation
		Session session = factory.openSession();
		Student student = session.get(Student.class, 148);

		System.out.println(student);

		session.close();

		Session session2 = factory.openSession();
		Student student1 = session2.get(Student.class, 148);

		System.out.println(student1);

		session2.close();
	}

}
