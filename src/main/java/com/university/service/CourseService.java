package com.university.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.university.model.CourseRegistration;
import com.university.repository.CourseDao;

@Service
public class CourseService
{
	@Autowired
	CourseDao dao;
	
	public String create(CourseRegistration cour)
	{
		 return dao.insert(cour);
	}
	
	public List<CourseRegistration> retrieve()
	{
		return dao.fetch();
	}
	
	public String updat(int id,CourseRegistration course)
	{
		return dao.updatebyId(id, course);
	}
	
	public void delete(int id) {
		System.out.println(dao.deletebyId(id));
	}
}
