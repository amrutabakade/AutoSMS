package com.campaignapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campaignapp.model.DeliveryLog;

public interface DeliveryLogRepository extends JpaRepository<DeliveryLog, Long> {
}