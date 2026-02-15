package com.springJDBC;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.springJDBC.dao.StudentDao;
import com.springJDBC.dao.StudentDaoImpli;

@Configuration  //Autowiring
@ComponentScan(basePackages = "com.springJDBC.dao")
public class JdbcConfig {
	@Bean("ds")
	public DataSource getDataSource() {
		
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
		ds.setUsername("root");
		ds.setPassword("Atish@123");
		
		return ds;
	}
	
	@Bean("jdbcTemplate")
	public JdbcTemplate getJdbcTemplete() {
		JdbcTemplate jdbcTemplete = new JdbcTemplate();
		jdbcTemplete.setDataSource(getDataSource());
		
		return jdbcTemplete;
	}
	@Bean("studentDao")
	public StudentDao getStudentDao() {
		StudentDaoImpli studentDaoImpli = new StudentDaoImpli();
		studentDaoImpli.setJdbcTemplete(getJdbcTemplete());
		
		return studentDaoImpli;
	}
	
}
