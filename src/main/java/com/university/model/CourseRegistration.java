package com.university.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseRegistration 
{
	private Integer  registrationId;
	private Integer studentId;
	private String studentName;
	private Integer courseCode;
	private String courseName;
	private String semester;
	private Integer credits;
	private String registrationStatus;
}
