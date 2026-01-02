package com.university.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.university.UniversityCourseRegistrationSystemApplication;
import com.university.model.CourseRegistration;
import com.university.service.CourseService;

@RestController
public class CourseController
{

	@Autowired
	CourseService se;
	
	@PostMapping("/storedata")
	public String store(@RequestBody CourseRegistration reg)
	{
		return se.create(reg);
	}
	
	@GetMapping("/print")
	public void printall()
	{
		System.out.println(se.retrieve());
	}
	
	@PutMapping("/updaate/{id}")
	public void updated(@PathVariable int id, @RequestBody  CourseRegistration course)
	{
		System.out.println(se.updat(id, course));
	}
	
	@DeleteMapping("/delett/{id}")
	public void deleted(@PathVariable int id)
	{
			se.delete(id);
	}
	
	
}
