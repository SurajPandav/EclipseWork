package com.hql.pagination.l8;



import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tut.Student;
import java.util.Arrays;

import jakarta.persistence.Query;

public class HQLPegination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		 Configuration cfg=new Configuration();
        cfg.configure("/com/tut/hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
        Session session= factory.openSession();
        
        Query query8=session.createQuery("from Student");
        
        query8.setFirstResult(0);
                                        // it will give 3 results  from the table     
        query8.setMaxResults(3);
        
        List<Student> list=query8.getResultList();
        
        for(Student st:list) {
        	System.out.println(st.getId()+":"+st.getName());
        	
        }
        session.close();
        factory.close();
	}

}
