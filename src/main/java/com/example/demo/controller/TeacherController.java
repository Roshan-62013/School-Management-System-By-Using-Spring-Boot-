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

import com.example.demo.entity.Teacher;
import com.example.demo.repository.TeacherRepository;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
	
	@Autowired
	private TeacherRepository tr;
	
	@GetMapping
	public List<Teacher> getAllTeacher(){
		return tr.findAll();
	}
	
	@GetMapping("{id}")
	public Teacher getTecherById(@PathVariable long id) {
		return tr.findById(id).orElse(null);
	}
	
	@PostMapping
	public Teacher createTeacher(@RequestBody Teacher t) {
		return tr.save(t);
	}
	
	@PutMapping("'{id}")
	public Teacher UpdateTeacher(@PathVariable long id, @RequestBody Teacher t) {
		Teacher t1 = tr.findById(id).orElse(null);
		if(t1!=null) {
			t1.setName(t.getName());
			t1.setSubject(t.getSubject());
			return tr.save(t1);
		}
		else {
			return null;
		}
	}
	
	@DeleteMapping("{id}")
	public void deleteTeacher(@PathVariable long id) {
		tr.deleteById(id);
	}

}
