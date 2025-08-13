package com.hql.l7;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.tut.Student;

public class HQLExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Configuration cfg=new Configuration();
         cfg.configure("/com/map/hibernate.cfg1.xml");
         SessionFactory factory=cfg.buildSessionFactory();
         Session session= factory.openSession();
         
         
         //fetching data
     /********************************************************************************/    
        // String query="from Student where city='lko'";
         
       //  String query="from Student as s where s.city=:x and s.certi.course=:y"; // if you want dynamic value then write like this
         
         
         
        // Query<Student> q=session.createQuery(query);
         
         
        // q.setParameter("x", "lko");       // for setting dynamic value
        // q.setParameter("y", "java"); 
         
         
         //single-Unique
         //multiple -list
         
//         List<Student> list=q.list();
//         
//         for(Student student:list) {
//        	 System.out.println(student.getName());
//         }
         
	/**************************************************************************************/	
         //deleting data
         
         Transaction tx =session.beginTransaction();
//         
//         Query q2=session.createQuery("delete from Student where city=:c");
//         q2.setParameter("c", "kan");
//         
//         int r=q2.executeUpdate();
//         System.out.println("Deleted:");
//         System.out.println(r);
         
     /**************************************************************************************/ 
         //Update data
         
//         Query q3=session.createQuery("update Student set city=:r where name=:n");
//         
//         q3.setParameter("r", "Delhi");
//         q3.setParameter("n", "Ankit");
//         
//         int r=q3.executeUpdate();
//         System.out.println("Updated:");
//       System.out.println(r);
         
    /*****************************************************************************************/
         //Join query
         
         Query q4=session.createQuery("select q.questionString,q.questionId,a.answer from Question as q INNER JOIN q.answer as a");
         
         List<Object[]>list3=q4.getResultList();
         
         for(Object[] arr:list3) {
        	 System.out.println(Arrays.toString(arr));
         }
         
       
         tx.commit();
         session.close();
         factory.close();
         
	}

}
