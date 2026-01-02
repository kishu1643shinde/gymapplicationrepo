package com.gym.GYMApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.GYMApplication.entity.Membership_plans;

@Repository
public interface Membership_plansRepository extends JpaRepository<Membership_plans, Integer> {

}
