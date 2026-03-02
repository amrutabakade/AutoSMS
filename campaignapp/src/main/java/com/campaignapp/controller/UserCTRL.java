package com.campaignapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.campaignapp.model.User;
import com.campaignapp.repository.UserRepository;


@RestController
@RequestMapping("/user")
public class UserCTRL {
    
	@Autowired
	private UserRepository impl;
	
	@GetMapping
	public List<User> findAll()
	{
		return impl.findAll();
	}
	
	@GetMapping("/{id}")
	public User findById(@PathVariable long id)
	{
		return impl.findById(id).orElse(null);
	}
	
	@PostMapping
	public String addUser(@RequestBody User user)
	{
		impl.save(user);
		return "added successfully";
	}
	
}
