package com.spring.jdbc.dao2;
import com.spring.jdbc.entities2.*;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.spring.jdbc.entities1.Student;


@Component("studentDao")
public class StudentDaoImpl implements StudentDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public int insert(Student student) {
		// TODO Auto-generated method stub
		
		 String query="insert into student(id,name,city) values(?,?,?)";
	       int r = this.jdbcTemplate.update(query,student.getId(),student.getName(),student.getCity());
		return r;
	}
	
	
	public int Change(Student student) {
		// TODO Auto-generated method stub
		String query="update student set name=? , city=? where id=?";
		int rr=this.jdbcTemplate.update(query,student.getName(),student.getCity(),student.getId());
		
		return rr;
	}
	
	
	public int delette(Student student) {
		// TODO Auto-generated method stub
		
		String query="delete from student where id=?";
		int r=this.jdbcTemplate.update(query,student.getId());
		return r;
	}
	
	
	//printing data of one student
	public Student getStudent(int studentId) {
		// TODO Auto-generated method stub
		String q="select * from student where id=?";
		RowMapper <Student> rowMapper = new RowMapperImpl(); 
		Student student=this.jdbcTemplate.queryForObject(q, rowMapper,studentId);
		return student;
	}
	
	//printing data of all student
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		
		String q="select * from student";
		List<Student> students=this.jdbcTemplate.query(q, new RowMapperImpl());
		return students;
	}

	

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}


	

	


	




	
	
	
}
