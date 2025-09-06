package com.example.student_test.controllers;

import com.example.student_test.models.Student;
import com.example.student_test.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	//endpoint to get all student
	@GetMapping("/")
	public List<Student> getStudents(){
		return studentService.findAll();
	}

	//endpoint to get a student by id
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable long id){
		Optional<Student> student = studentService.findById(id);
		if(student.isPresent()){
			return new ResponseEntity<Student>(student.get(), HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	//endpoint to save a student
	 @PostMapping("/add-student")
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		 Student createdStudent = studentService.save(student);
		 return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);

	 }

	 //endpoint to update a student
	@PutMapping("/update/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable long id, @RequestBody Student student) {
		Optional<Student> existingStudent = studentService.findById(id);
		if(existingStudent.isPresent()) {
			existingStudent.get().setName(student.getName());
			existingStudent.get().setEmail(student.getEmail());
			existingStudent.get().setAddress(student.getAddress());
			studentService.save(existingStudent.get());
			return new ResponseEntity<>(existingStudent.get(), HttpStatus.OK);
		}
		else{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	//endpoint to delete a student
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Student> deleteStudent(@PathVariable long id){
		Optional<Student> existingStudent = studentService.findById(id);
		if(existingStudent.isPresent()) {
			studentService.deleteById(id);
			return new ResponseEntity<>( HttpStatus.OK);
		}
		else{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}


}
