package com.studentService.studentModel;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ModelDTO
{
	private Long rolllNo;
	private String studName;
	private String studMobile;
	private String studEmail;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private Date studDateOfBirth;
	private String studStatusName;
	
	private String depCode;
	private String depName;
	private Long depLevel;
	private String depStatusName;
	
}
