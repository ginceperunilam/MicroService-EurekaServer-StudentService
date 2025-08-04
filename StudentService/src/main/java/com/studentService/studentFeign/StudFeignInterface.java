package com.studentService.studentFeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.studentService.studentModel.DepartmentDTO;
import com.studentService.studentModel.StatusDTO;

@FeignClient(name="ConfigParameterService")
public interface StudFeignInterface
{
	@GetMapping("department/findById")
	public DepartmentDTO findDepartmentById(@RequestParam Long depId);
	
	@GetMapping("status/findById/{statusId}")
	public ResponseEntity<StatusDTO> findStatusById(@PathVariable Long statusId);
}
