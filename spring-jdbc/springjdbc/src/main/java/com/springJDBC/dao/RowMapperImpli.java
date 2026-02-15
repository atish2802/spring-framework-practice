package com.springJDBC.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.springJDBC.entity.Student;

public class RowMapperImpli implements RowMapper<Student> {

	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

		Student student = new Student();
		
		student.setsID(rs.getInt(1));
		student.setsName(rs.getString(2));
		student.setsCity(rs.getString(3));
		
		return student;
	}

}
