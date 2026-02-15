package com.springJDBC.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.springJDBC.entity.Student;

@Component("StudentDao")     //Autowired

public class StudentDaoImpli implements StudentDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplete;
	
	public int insert(Student student) {
		
		String query = "INSERT INTO  student (sId ,sName ,sCity) values(?,?,?)";
		
		int r = this.jdbcTemplete.update(query,student.getsID(),student.getsName(),student.getsCity());
		
		return r;
	}

	public JdbcTemplate getJdbcTemplete() {
		return jdbcTemplete;
	}

	public void setJdbcTemplete(JdbcTemplate jdbcTemplete) {
		this.jdbcTemplete = jdbcTemplete;
	}

	@Override
	public int update(Student student) {
		
		String query = "UPDATE student set sName = ? , sCity = ? WHERE sID = ? ";
		
		int r = this.jdbcTemplete.update(query,student.getsName(),student.getsCity(),student.getsID());
		
		return r; 
	}

	@Override
	public int delete(Student student) {
		
		String query = "Delete from  student WHERE sId = ?";
		
		int r = this.jdbcTemplete.update(query,student.getsID());
		
		return r;
		
	}

	public Student getStudent(int studentId) {
		String query = "SELECT  * FROM student WHERE  sId = ?";
		RowMapper<Student> rowMapper = new RowMapperImpli();
		
		Student student = this.jdbcTemplete.queryForObject(query, rowMapper,studentId);
		
		return student;
	}

	public List<Student> getAllStudents() {
		String query = "SELECT * FROM student";
		List<Student> stud = this.jdbcTemplete.query(query, new RowMapperImpli());
		return stud;
	}


}
