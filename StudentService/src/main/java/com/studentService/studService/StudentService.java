package com.studentService.studService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.studentService.StudentRepository.StudentRepository;
import com.studentService.studentFeign.StudFeignInterface;
import com.studentService.studentModel.DepartmentDTO;
import com.studentService.studentModel.ModelDTO;
import com.studentService.studentModel.StatusDTO;
import com.studentService.studentModel.Student;

@Service
public class StudentService
{
	@Autowired
	StudentRepository studentRepository;
	@Autowired
	StudFeignInterface studFeignInterface;
	
	public List<Student> save(List<Student> students)
	{
		return studentRepository.saveAll(students);
	}

	public ModelDTO getStudentDetails(Long studId)
	{
		Student student = studentRepository.findById(studId).get();
		ModelDTO modelDTO = new ModelDTO();
		if(student != null)
		{
			DepartmentDTO department = studFeignInterface.findDepartmentById(student.getDepId());
			ResponseEntity<StatusDTO> statusResponse = studFeignInterface.findStatusById(student.getStatusId());
			StatusDTO status = null;
			if(statusResponse != null)
				status = statusResponse.getBody();
			
			if(department != null)
			{
				ResponseEntity<StatusDTO> depStatusResponse = studFeignInterface.findStatusById(department.getStatus().getStatusId());
				StatusDTO depStatus = null;
				if (depStatusResponse != null)
					depStatus = depStatusResponse.getBody();
				
				modelDTO.setDepStatusName(depStatus.getStatusName());
			}
			
			modelDTO.setRolllNo(student.getStudRollNo());
			modelDTO.setStudName(student.getStudName());
			modelDTO.setStudMobile(student.getStudMobile());
			modelDTO.setStudEmail(student.getStudEmail());
			modelDTO.setStudDateOfBirth(student.getStudDateOfBirth());
			modelDTO.setStudStatusName(status.getStatusName());
			
			modelDTO.setDepCode(department.getDepCode());
			modelDTO.setDepName(department.getDepName());
			modelDTO.setDepLevel(department.getDepLevel());
			
		}
		return modelDTO;
	}

	public ArrayList<ModelDTO> findByDepartmentAndState(Long depId, String state)
	{
		ArrayList<ModelDTO> modelDTOs = new ArrayList<>();
		List<Student> students = studentRepository.findByDepIdAndStudState(depId, state);
		if(students != null)
		{
			for(Student student: students)
			{
				ModelDTO modelDTO = new ModelDTO();
				
				DepartmentDTO department = studFeignInterface.findDepartmentById(student.getDepId());
				ResponseEntity<StatusDTO> statusResponse = studFeignInterface.findStatusById(student.getStatusId());
				StatusDTO status = null;
				if (statusResponse != null)
					status = statusResponse.getBody();
				
				if(department != null)
				{
					ResponseEntity<StatusDTO> depStatusResponse = studFeignInterface.findStatusById(department.getStatus().getStatusId());
					StatusDTO depStatus = null;
					if (depStatusResponse != null)
						depStatus = depStatusResponse.getBody();
					
					modelDTO.setDepStatusName(depStatus.getStatusName());
				}
				
				modelDTO.setRolllNo(student.getStudRollNo());
				modelDTO.setStudName(student.getStudName());
				modelDTO.setStudMobile(student.getStudMobile());
				modelDTO.setStudEmail(student.getStudEmail());
				modelDTO.setStudDateOfBirth(student.getStudDateOfBirth());
				modelDTO.setStudStatusName(status.getStatusName());
				
				modelDTO.setDepCode(department.getDepCode());
				modelDTO.setDepName("Name Is:"+department.getDepName());
				modelDTO.setDepLevel(department.getDepLevel());
				
				modelDTOs.add(modelDTO);
			}
		}
		return modelDTOs;
	}

}
