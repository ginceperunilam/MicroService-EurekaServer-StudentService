package com.studentService.studentModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusDTO
{
	private Long statusId;
	private String statusCode;
	private String statusName;
}
