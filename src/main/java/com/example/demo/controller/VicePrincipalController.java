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

import com.example.demo.entity.VicePrincipal;
import com.example.demo.repository.VicePrincipalRepository;

@RestController
@RequestMapping("/viceprincipals")
public class VicePrincipalController {
	
	@Autowired
	private VicePrincipalRepository vr;
	
	@GetMapping
	public List<VicePrincipal> getAllVicePrincipal(){
		return vr.findAll();
	}
	
	@GetMapping("{id}")
	public VicePrincipal getVicePrincipalById(@PathVariable long id) {
		return vr.findById(id).orElse(null);
	}
	
	@PostMapping
	public VicePrincipal createVicePrincipal(@RequestBody VicePrincipal vp) {
		return vr.save(vp);
	}

	@PutMapping("{id}")
	public VicePrincipal updateVicePrincipal(@PathVariable long id, @RequestBody VicePrincipal vp) {
		VicePrincipal vp1 = vr.findById(id).orElse(null);
		if(vp1!=null) {
			vp1.setName(vp.getName());
			vp1.setDepartment(vp.getDepartment());
			return vr.save(vp1);
		}
		else {
			return null;
		}
	}
	
	@DeleteMapping("{id}")
	public void deleteById(@PathVariable long id) {
		vr.deleteById(id);
	}
}
