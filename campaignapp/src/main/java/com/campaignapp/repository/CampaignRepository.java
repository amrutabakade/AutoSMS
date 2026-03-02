package com.campaignapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campaignapp.model.Campaign;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {
}