package com.tut;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

import org.hibernate.Session;

import org.hibernate.Transaction;

public class Emdemo {
	public static void main(String [] args) {
		
		Configuration cfg=new Configuration();
        cfg.configure("/com/tut/hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
        
        
        
        Student student1=new Student();
        student1.setId(145);
        student1.setName("Ankit");
        student1.setCity("lko");
        
        
        Cerificate ceri1=new Cerificate();
        ceri1.setCourse("java");
        ceri1.setDuration("4 month");
        
        
        Student student2=new Student();
        student2.setId(146);
        student2.setName("sujal");
        student2.setCity("kan");
        
       
        
        
        Cerificate ceri2=new Cerificate();
        ceri2.setCourse("c");
        ceri2.setDuration("2 month");
        
        student1.setCerti(ceri1);
        student2.setCerti(ceri2);
        
        
       Session s=factory.openSession();
        Transaction tx=s.beginTransaction();
        
        s.persist(student1);
        s.persist(student2);
        
        
        tx.commit();
        s.close();
        
        factory.close();
	}

}
