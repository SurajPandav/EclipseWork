package com.spring.orm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       
    	ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
    	
    	StudentDao studentDao=context.getBean("StudentDao", StudentDao.class);
//    	Student student=new Student(2325,"Rahul singh","Delhi");
//    	
//    	int r=studentDao.insert(student);
//    	System.out.println("done" + r);
    	
    	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    	
    	boolean go=true;
    	while(go) {
    	System.out.println("PRESS 1 for add new student");
    	System.out.println("PRESS 2 for display all student");
    	System.out.println("PRESS 3 for get detail of single student");
    	System.out.println("PRESS 4 for delete student");
    	System.out.println("PRESS 5 for update student");
    	System.out.println("PRESS 6 for Exit");
    	
    	try {
    		int input=Integer.parseInt(br.readLine());
    		
    		switch (input) {
    		
    		case 1:
    			System.out.println("Enter user id");
    			int uId=Integer.parseInt(br.readLine());
    			
    			System.out.println("Enter Name");
    			String uName=br.readLine();
    			
    			System.out.println("Enter City");
    			String uCity=br.readLine();
    			
    			Student s=new Student();
    			s.setSid(uId);
    			s.setSname(uName);
    			s.setScity(uCity);
    			
    			
    			int r=studentDao.insert(s);
    			System.out.println(r+" Student added");
    			System.out.println("*******************************");
    			System.out.println();
    			
    			break;
    			
              case 2:
            	  System.out.println("*******************************");
    			List<Student> allStudent=studentDao.getAllStudent();
    			
    			for(Student st :allStudent) {
    				System.out.println("Name : "+ st.getSname());
    				System.out.println("Id : "+ st.getSid());
    				System.out.println("City : "+ st.getScity());
    				System.out.println("......................................");
        			System.out.println();
    			}
    			System.out.println("*******************************");
    			break;
    			
               case 3:
            	   System.out.println("Enter user id");
       			int userId=Integer.parseInt(br.readLine());
       			Student student1=studentDao.getStudent(userId);
       			System.out.println("......................................");
       			System.out.println("Name : "+ student1.getSname());
				System.out.println("Id : "+ student1.getSid());
				System.out.println("City : "+ student1.getScity());
				System.out.println("......................................");
    			System.out.println();
	            break;
	            
               case 4:
            	   System.out.println("Enter user id");
          			int useId=Integer.parseInt(br.readLine());
          			studentDao.deleteStudent(useId);
          			System.out.println("student deleted");
          			System.out.println("......................................");
        			System.out.println();
	           break;
	           
               case 5:

            	   System.out.println("Enter user id");
       			int updId=Integer.parseInt(br.readLine());   
            	   
       			System.out.println("Enter Name");
       			String updName=br.readLine();
       			
       			System.out.println("Enter City");
       			String updCity=br.readLine();
       			
       			Student ss=new Student();
       			
       			ss.setSid(updId);
       			ss.setSname(updName);
       			ss.setScity(updCity);
       			
       			studentDao.updateStudent(ss);
       			System.out.println("Student updated");
       			System.out.println("*************************************");
	           break;
	           
               case 6:
	           go=false;
	           break;
    		
    		}
    		
    	}catch(Exception e) {
    		System.out.println("Invalid input Try with another one!!");
    		System.out.println(e.getMessage());
    	}
    	
    	}
    	System.out.println("Thank you!!");
    }
}
