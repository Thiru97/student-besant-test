package com.example.student_test.services;

import com.example.student_test.models.Student;
import com.example.student_test.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

	StudentRepository studentRepository;

	@Autowired
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	// get all students
	public List<Student> findAll() {
		return studentRepository.findAll();
	}
	// Get student by id
	public Optional<Student> findById(long id) {
		return studentRepository.findById(id);
	}
	// Save Student profile
	public Student save(Student student) {
		return studentRepository.save(student);
	}
	// remove Student
	public void deleteById(long id) {
		studentRepository.deleteById(id);
	}

}
