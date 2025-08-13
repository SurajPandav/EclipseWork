package com.criteriaAPI.l13;

import org.hibernate.Session; 
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Criteria;
import com.tut.Student;
import org.hibernate.criterion.Restrictions;



public class CriteriaExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration cfg=new Configuration();
        cfg.configure("/com/tut/hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
        Session s=factory.openSession();
        
        //criteriaApi is used to to fetch data without using query  it is deprecated from hibernate 6
        
        Criteria c=s.createCriteria(Student.class);
        
        c.add(Restrictions.eq("certi.course","java"));
       // c.add(Restrictions.like("certi.course","java%"));
        
        List<Student> students=c.list();
        
        for(Student st:students) {
        	System.out.println(st);
        }
	}

}
