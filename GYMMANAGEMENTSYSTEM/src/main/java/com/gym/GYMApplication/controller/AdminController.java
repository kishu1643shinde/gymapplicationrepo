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

import com.gym.GYMApplication.entity.Trainers;
import com.gym.GYMApplication.services.TrainerService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	@Autowired
	TrainerService trainersServices;
	
	
//	add Trainers...
	
	@PostMapping("/addtrainer")
	public Trainers addTrainers(@RequestBody Trainers trainer) {
		return trainersServices.addTrainer(trainer);
	}
	
	//get All Trainers
	
	@GetMapping("/gettrainers")
	public ResponseEntity<?> getAllTrainers() {
		List<Trainers> list = trainersServices.getAllTrainers();
		if(!list.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No trainer Found");
		}
		return ResponseEntity.ok(list);
	}
	
//  Edit Trainer...
	
	@PutMapping("/updatetrainer/{id}")
	public Trainers updateTrainers(@PathVariable Integer id, @RequestBody Trainers trainer) {
		return trainersServices.updateTrainer(id, trainer);
	}
	
	//delete Trainer
	
	@DeleteMapping("/deletetrainer/{id}")
    public Trainers deleteTrainer(@PathVariable("id") Integer id) {
        return trainersServices.deleteTrainer(id);
    }
}
