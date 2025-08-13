package com.sql.l9;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

public class SQLExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Configuration cfg=new Configuration();
	        cfg.configure("/com/tut/hibernate.cfg.xml");
	        SessionFactory factory=cfg.buildSessionFactory();
	        Session session= factory.openSession();
	        
	        String quer="select* from student";
	        
	        NativeQuery nq=session.createNativeQuery(quer);
	        
	        List<Object[]> list =nq.list();
	        
	        for(Object[] student:list) {
	        	System.out.println(Arrays.deepToString(student));
	        }
	        
	}

}
