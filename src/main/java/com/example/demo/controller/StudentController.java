package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private StudentRepository sr;
	
	@GetMapping
	public List<Student>getAllStudent(){
		return sr.findAll();
	}
	
	@GetMapping("{id}")
	public Student  getStudentById(@PathVariable long id) {
		return sr.findById(id).orElse(null);
	}
	
	@PostMapping
	public Student createStudent(@RequestBody Student s) {
		return sr.save(s);
	}
	
	
	@PutMapping("{id}")
	public Student updateStudent(@PathVariable long id, @RequestBody Student s) {
		Student st = sr.findById(id).orElse(null);
		if(st!=null) {
			st.setName(s.getName());
			st.setGrade(s.getGrade());
			return sr.save(st);
		}
		else {
			return null;
		}
	}
	
	@DeleteMapping("{id}")
	public void deleteById(@PathVariable Long id) {
		sr.deleteById(id);
	}
}
