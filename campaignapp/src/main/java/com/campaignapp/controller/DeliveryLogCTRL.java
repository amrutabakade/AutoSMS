package com.campaignapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.campaignapp.model.DeliveryLog;
import com.campaignapp.repository.DeliveryLogRepository;


@RestController
@RequestMapping("/deliveryLog")
public class DeliveryLogCTRL {
    
	@Autowired
	private DeliveryLogRepository impl;
	
	@GetMapping
	public List<DeliveryLog> findAll()
	{
		return impl.findAll();
	}
	
	@GetMapping("/{id}")
	public DeliveryLog findById(@PathVariable long id)
	{
		return impl.findById(id).orElse(null);
	}
	
	@PostMapping
	public String addDeliveryLog(@RequestBody DeliveryLog deliveryLog)
	{
		impl.save(deliveryLog);
		return "added successfully";
	}
	
}

