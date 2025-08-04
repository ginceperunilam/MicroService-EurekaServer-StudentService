package com.studentService.StudentRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentService.studentModel.Student;

public interface StudentRepository extends JpaRepository<Student, Long>
{

	List<Student> findByDepIdAndStudState(Long depId, String state);

}
