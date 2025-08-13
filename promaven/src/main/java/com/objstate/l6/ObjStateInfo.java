package com.objstate.l6;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.tut.Student;

public class ObjStateInfo {

	// Basically Hibernate object goes through various state before storing into
	// database

	
	/*
	1.Transient State-
	 when we create any obj and set the values using getter/setter or constructor
	 then the obj is in the transient state
	 
        Student student1=new Student();
        student1.setId(145);
        student1.setName("Ankit");
        student1.setCity("lko");
	 
	 */
	
	/*
	 2.Persistent State-
	 *when we save the obj using session's save/persist method then object is in the persistent method.
	 *In this state obj is assosiated with both session and database.
	 *so even if we change any obj value after saving, it will update the value in database the also 
	 
	   Student student1=new Student();
        student1.setId(145);
        
        student1.setName("Ankit");
        student1.setCity("lko");
        
        Session s=factory.openSession();
        Transaction tx=s.beginTransaction();
        
        s.persist(student1);
        
        student1.setName("Jhon");
        
        tx.commit();
        s.close();
      
	 */ 
	
	/*
	 3.Detached state-
	 *when we close the session then the object will not be associated with session anymore
	 *but object is saved in database.
	 *we can go into persistent state using update or merge
	 */
	
	
	
}
