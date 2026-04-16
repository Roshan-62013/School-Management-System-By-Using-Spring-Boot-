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

import com.example.demo.entity.Principal;
import com.example.demo.repository.PrincipalRepository;

@RestController
@RequestMapping("/principals")
public class PrincipalController {
	
	@Autowired
	private PrincipalRepository pr;
	
	@GetMapping
	public List<Principal> getAllPrincipal(){
		return pr.findAll();
	}
	
	@GetMapping("{id}")
	public Principal getPrincipalById(@PathVariable long id) {
		return pr.findById(id).orElse(null);
	}
	
	
	@PostMapping
	public Principal createPrincipal(@RequestBody Principal p) {
		return pr.save(p);
		
	}
	
	
	@PutMapping("{id}")
	public Principal UpdatePrincipal(@PathVariable long id, @RequestBody Principal p) {
		Principal pal = pr.findById(id).orElse(null);
		if(pal!=null) {
			pal.setName(p.getName());
			pal.setExperience(p.getExperience());
			return pr.save(pal);
		}
		else {
			return null;
		}
	}
	
	
	@DeleteMapping("{id}")
	public void deletePrincipal(@PathVariable long id) {
		pr.deleteById(id);
	}
	
}