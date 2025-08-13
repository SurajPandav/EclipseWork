package com.map.manytomany;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;


@Entity
public class Emp {

	@Id
	private int Eid;
	private String name;
	
	
	@ManyToMany
	private List<Project> projects;


	public int getEid() {
		return Eid;
	}


	public void setEid(int eid) {
		Eid = eid;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public List<Project> getProjects() {
		return projects;
	}


	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}


	public Emp(int eid, String name, List<Project> projects) {
		super();
		Eid = eid;
		this.name = name;
		this.projects = projects;
	}


	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "Emp [Eid=" + Eid + ", name=" + name + ", projects=" + projects + "]";
	}


	
	
	
}
