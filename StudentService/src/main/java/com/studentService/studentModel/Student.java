package com.studentService.studentModel;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="STUDENT", uniqueConstraints =@UniqueConstraint(columnNames= {"STUDENT_ID"}))
public class Student
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="STUD_ID")
	private Long studentId;
	@Column(name="STUD_ROLL_NO", nullable = false, unique=true)
	private Long studRollNo;
	@Column(name="STUD_NAME", nullable=false, length=200)
	private String studName;
	@Column(name="STUD_DISTRICT", nullable=false, length=200)
	private String studDistrict;
	@Column(name="STUD_STATE", nullable=false, length=200)
	private String studState;
	@Column(name="STUD_MOBILE", unique=true, length=13)
	private String studMobile;
	@Column(name="STUD_EMAIL", length=100)
	@Email(message="Invalid Email Format")//validate email format
	private String studEmail;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="dd-MM-yyyy")
	@Temporal(TemporalType.DATE)
	@Column(name="STUD_DATE_OF_BIRTH")
	private Date studDateOfBirth;
//	@ManyToOne
	@Column(name="DEP_ID")
	private Long depId;
//	@ManyToOne
	@Column(name="STATUS_ID", nullable=false)
	private Long statusId;
}
