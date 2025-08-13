package com.spring.jdbc.dao1;

import java.util.List;

import com.spring.jdbc.entities1.Student;

public interface StudentDao {

	public int insert(Student student );
	public int Change(Student student);
	public int delette(Student studentId);
	public Student getStudent(int studentId);
	public List<Student> getAllStudents();
}
