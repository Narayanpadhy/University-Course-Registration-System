package com.university.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.university.model.CourseRegistration;

@Repository
public class CourseDao 
{
	@Autowired
	JdbcTemplate jdbc;

	public String insert(CourseRegistration course)
	{
		String query="insert into courseregister(studentId,studentName,courseCode,courseName,semester,credits,registrationStatus) values(?,?,?,?,?,?,?)";
		int update = jdbc.update(query,course.getStudentId(),course.getStudentName(),course.getCourseCode(),course.getCourseName(),course.getSemester(),course.getCredits(),course.getRegistrationStatus());
		return update > 0 ?"registration sucefully":"registration failed";
	}
	
	public List<CourseRegistration> fetch()
	{
		String query="select * from courseregister";
		List<CourseRegistration> query2 = jdbc.query(query, new BeanPropertyRowMapper<>(CourseRegistration.class));
		return query2;
	}
	
	public String updatebyId(int id,CourseRegistration course)
	{
		String query="update courseregister set studentName =? where studentId =?";
		int update = jdbc.update(query,course.getStudentName(),id);
		return update > 0 ?"Name update sucefully":"update failed";
	}
	
	public String deletebyId(int id)
	{
		String query="DELETE FROM courseregister WHERE registrationId =?";
		int update = jdbc.update(query,id);
		return update > 0 ?"delete sucefully":"delete unsucess";
				
	}
}
