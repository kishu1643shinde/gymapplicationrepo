package com.gym.GYMApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.GYMApplication.entity.Trainers;

@Repository
public interface TrainerRepository extends JpaRepository<Trainers, Integer> {
	
}
