package com.campaignapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.campaignapp.model.Campaign;
import com.campaignapp.repository.CampaignRepository;


@RestController
@RequestMapping("/campaign")
public class CampaignCTRL {
    
	@Autowired
	private CampaignRepository impl;
	
	@GetMapping
	public List<Campaign> findAll()
	{
		return impl.findAll();
	}
	
	@GetMapping("/{id}")
	public Campaign findById(@PathVariable long id)
	{
		return impl.findById(id).orElse(null);
	}
	
	@PostMapping
	public String addCampaign(@RequestBody Campaign campaign)
	{
		impl.save(campaign);
		return "added successfully";
	}
	
}
