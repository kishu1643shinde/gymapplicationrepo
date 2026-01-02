package com.gym.GYMApplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "membership_plans")
@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates no-args constructor
@AllArgsConstructor // Generates all-args constructor
public class Membership_plans {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int plan_id;
	
	@Column(name = "plan_name", nullable = false, length = 100)
	private String plan_name;
	
	@Column(name = "duration_months", nullable = false)
	private int duration_months;
	
	@Column(name = "price", nullable = false)
	private int price;
}
