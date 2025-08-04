package com.studentService.studentController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentService.studService.StudentService;
import com.studentService.studentModel.ModelDTO;
import com.studentService.studentModel.Student;

@RestController
@RequestMapping("/student")
public class StudentController
{
	@Autowired
	StudentService studentservice;
	
	@PostMapping("/save")
	public List<Student> saveStudent(@RequestBody List<Student> students)
	{
		return studentservice.save(students);
	}
	
	@GetMapping("/studDetails/{studId}")
	public ModelDTO getStudentDetails(@PathVariable Long studId)
	{
		return studentservice.getStudentDetails(studId);
	}
	
	@GetMapping("/studDet/{depId}/{state}")
	public ArrayList<ModelDTO> getStudentDetails(@PathVariable Long depId, @PathVariable String state)
	{
		return studentservice.findByDepartmentAndState(depId,state);
	}
}
