package com.campaignapp.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_log",
       indexes = {
           @Index(name = "idx_dl_campaign", columnList = "campaign_id"),
           @Index(name = "idx_dl_user", columnList = "user_id"),
           @Index(name = "idx_dl_campaign_user", columnList = "campaign_id,user_id"),
           @Index(name = "idx_dl_time", columnList = "event_time")
       }
)
public class DeliveryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id", nullable = false, updatable = false)
    private Long logId;

    @Column(name="campaign_id")
    private Long campaignId;

	@Column(name="user_id")
    private Long userId;
    
    @Column(name = "status", nullable = false, length = 10)
    private String status; // SENT / FAILED

    @CreationTimestamp
    @Column(name = "event_time", nullable = false, updatable = false)
    private LocalDateTime eventTime;

    // --- getters & setters ---

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }
    
    /**
	 * @return the campaignId
	 */
	public Long getCampaignId() {
		return campaignId;
	}
	/**
	 * @param campaignId the campaignId to set
	 */
	public void setCampaignId(Long campaignId) {
		this.campaignId = campaignId;
	}
	/**
	 * @return the userId
	 */
	public Long getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	/**
	 * @return the eventTime
	 */
	public LocalDateTime getEventTime() {
		return eventTime;
	}
	/**
	 * @param eventTime the eventTime to set
	 */
	public void setEventTime(LocalDateTime eventTime) {
		this.eventTime = eventTime;
	}

    
}