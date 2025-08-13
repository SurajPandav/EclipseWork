package com.spring.jdbc2;
import com.spring.jdbc.dao2.*;
import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.spring.jdbc.dao2.StudentDao;
import com.spring.jdbc.dao2.StudentDaoImpl;

@Configuration
@ComponentScan(basePackages = "com.spring.jdbc.dao2")
public class JdbcConfig {

	@Bean(name = "ds")
	public DataSource getDataSource() {
		DriverManagerDataSource ds=new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
		ds.setUsername("root");
		ds.setPassword("9309562444");
		
		return ds;
	}
	
	@Bean(name = "JdbcTemplate")
	public JdbcTemplate getTemplate() {
		JdbcTemplate jdbcTemplate=new JdbcTemplate();
		jdbcTemplate.setDataSource(getDataSource());
		return jdbcTemplate;
	}
	
//	@Bean(name="studentDao")
//	public StudentDao getStudentDao() {
//		StudentDaoImpl studentDao=new StudentDaoImpl();     // we need this when autowiring is not done
//		studentDao.setJdbcTemplate(getTemplate());
//		return studentDao;
//	}
}
