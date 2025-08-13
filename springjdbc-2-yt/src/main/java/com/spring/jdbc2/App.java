package com.spring.jdbc2;
import com.spring.jdbc.dao2.*;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.spring.jdbc.dao1.StudentDao;
import com.spring.jdbc.entities1.Student;
import com.spring.jdbc.dao2.*;
/**
 * Hello world!
 *
 */

//without using XML
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "program started....." );
        
        ApplicationContext context=new AnnotationConfigApplicationContext(JdbcConfig.class);
       
      // StudentDao studentDao=context.getBean("studentDao",StudentDao.class);
        StudentDaoImpl studentDao=context.getBean("studentDao",StudentDaoImpl.class);

         //Insert Operation
//       Student student=new Student();
//        student.setId(365);
//        student.setName("ram");
//        student.setCity("kolkata");
//        
//       int result= studentDao.insert(student);
//       
//       System.out.println("Student added "+result);
//        
//       
       
       //Update operation
//        Student student=new Student();
//        student.setId(666);
//        student.setName("mark");
//        student.setCity("kanpur");
//        
//        int resul=studentDao.Change(student);
//        System.out.println("data changed"+resul);
       
       
       
       //Delete Operation
//       Student student=new Student();
//       student.setId(666);
//       int result=studentDao.delette(student);
//       System.out.println("deleted" +result);
       
              //or0.....
      
     // int result=studentDao.delette(365);  //you need to do changes in StudentDao and StudentDaoimpl class 
    // System.out.println("deleted" +result);
       
//       printing data of one student
//       Student student=studentDao.getStudent(222);
//       System.out.println(student);
       
       
       //printing data of all student
       List<Student> student=studentDao.getAllStudents();
       for(Student s:student)
       {
    	   System.out.println(s);
       }
       
    }
}
