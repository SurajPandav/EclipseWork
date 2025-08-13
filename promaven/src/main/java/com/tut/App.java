package com.tut;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )throws IOException
    {
    	 System.out.println( "Hello World!" );
         Configuration cfg=new Configuration();
         cfg.configure("/com/tut/hibernate.cfg.xml");
         SessionFactory factory=cfg.buildSessionFactory();
       // factory.getCurrentSession();
         
         //creating student
         
         Student st=new Student();
         st.setId(101);
         st.setName("jhon");
         st.setCity("sangli");
         
         System.out.println(st);
         
         //creating address object
         
         Address ad=new Address();
         ad.setStreet("street1");
         ad.setCity("sangli");
         ad.setOpen(true);
         ad.setAddedDate(new Date());
         ad.setX(1234.23);
         
         FileInputStream fis =new FileInputStream("src/main/java/space.jpg");
         byte[] data=new byte[fis.available()];
         fis.read(data);
         ad.setImage(data);
         
         
         
         
         
       Session session= factory.openSession();
       Transaction tx =session.beginTransaction();
       session.persist(st);
       session.persist(ad);
       tx.commit();
       session.close();
         //System.out.println(factory.isClosed);
    }
}
