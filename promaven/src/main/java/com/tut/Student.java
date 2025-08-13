package com.tut;



import org.hibernate.annotations.Cache;

import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;

@Entity                         //(name="student_detail")  you can change name of your table like this
//@Cacheable                             //it is for second level cache
//@Cache(usage=CacheConcurrencyStrategy.READ_ONLY) //it is for second level cache
public class Student {                        //@Table(name="student_detail") this way also you can change name of table in database 


	
	@Id
	private int id;
	private String name;
	private String city;
	
	private Cerificate certi;
	
	public Student(int id, String name, String city) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
	
	

	public Cerificate getCerti() {
		return certi;
	}

	public void setCerti(Cerificate certi) {
		this.certi = certi;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.id+" : "+this.name+" : "+this.city;
	}

	
	
	
	

}
