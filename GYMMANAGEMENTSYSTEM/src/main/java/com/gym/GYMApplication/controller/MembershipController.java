package com.gym.GYMApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.GYMApplication.entity.Membership_plans;
import com.gym.GYMApplication.services.Membership_plansServices;

@RestController
@RequestMapping("/api/admin")
public class MembershipController {
	@Autowired
	Membership_plansServices memplansservices;
	
	//Add Membership_plan
	
	@PostMapping("/addmembershipplans")
	public Membership_plans membership_plans(@RequestBody Membership_plans membership_plans) {
		return memplansservices.addMembershipplans(membership_plans);
	}
	
	//Edit Membership Plan
	@PutMapping("/updatememberplan/{id}")
	public Membership_plans updatemembplan(@PathVariable Integer id, @RequestBody Membership_plans memberplan) {
		return memplansservices.updateMemberplan(id, memberplan);
	}
	
	//Delete Membership Plan
	@DeleteMapping("/deletememberplan/{id}")
	public Membership_plans deleteMemberplan(@PathVariable Integer id) {
		return memplansservices.deleteMemberplan(id);
	}
	
	//getAll Membership Plan
	@GetMapping("/getAllmembers")
	public ResponseEntity<?> getAllmembersplan(){
		List<Membership_plans> list = memplansservices.getAllmembersplan();
		if(list.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Data Not Present in database");
		}
		return ResponseEntity.ok(list);
	}
}
