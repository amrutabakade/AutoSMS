package com.campaignapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.campaignapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}