package com.gym.GYMApplication.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.GYMApplication.entity.Membership_plans;
import com.gym.GYMApplication.repository.Membership_plansRepository;

@Service
public class Membership_plansServices {

	@Autowired
	Membership_plansRepository memplanrepo;
	
	//Add Membership_plan
	public Membership_plans addMembershipplans(Membership_plans membershipplans) {
		return memplanrepo.save(membershipplans);
	}
	
	//Edit Membership Plan
	public Membership_plans updateMemberplan(Integer id, Membership_plans updatememberplan) {
		Membership_plans memberplan = memplanrepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Membership_plans Not Found With Id: "+id));
		memberplan.setPlan_name(updatememberplan.getPlan_name());
		memberplan.setDuration_months(updatememberplan.getDuration_months());
		memberplan.setPrice(updatememberplan.getPrice());
		return memplanrepo.save(memberplan);
	}
	
	//Delete Membership Plan
	public Membership_plans deleteMemberplan(Integer id) {
		Membership_plans memberplain = memplanrepo.findById(id)
				.orElseThrow(()-> new RuntimeException(" Membership_plans Not Found With Id: "+id));
		memplanrepo.delete(memberplain);
		return memberplain;
	}
	
	//getAll Membership Plan
	public List<Membership_plans> getAllmembersplan(){
		return memplanrepo.findAll();
	}
}
