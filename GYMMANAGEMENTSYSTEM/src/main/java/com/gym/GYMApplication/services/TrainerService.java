package com.gym.GYMApplication.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gym.GYMApplication.entity.Trainers;
import com.gym.GYMApplication.entity.User;
import com.gym.GYMApplication.repository.TrainerRepository;
import com.gym.GYMApplication.repository.UserRepository;
import com.gym.GYMApplication.entity.Role;


@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainerRepository;

    @Autowired
    private UserRepository userRepository;

    public Trainers addTrainer(Trainers trainer) {

        // 1. User check
        User user = userRepository.findById(trainer.getUser_id())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Role update USER -> TRAINER
        user.setRole(Role.TRAINER);
        userRepository.save(user);

        // 3. Trainer table me entry
        return trainerRepository.save(trainer);
    }
    
    //getAll Trainers
    
    public List<Trainers> getAllTrainers() {
    	return trainerRepository.findAll();
    }
    
    //Update Trainer...
    public Trainers updateTrainer(Integer id, Trainers updatetrainer) {
    	Trainers trainer = trainerRepository.findById(id)
    			.orElseThrow(()-> new RuntimeException("Trainer Not Found With Id: "+id));
    	trainer.setExperience(updatetrainer.getExperience());
    	trainer.setSpecialization(updatetrainer.getSpecialization());
    	return trainerRepository.save(trainer);
    }
    
    //Delete Trainer
    
    public Trainers deleteTrainer(Integer id) {

        Trainers trainer = trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer Not Found With Id: " + id));

        User user = userRepository.findById(trainer.getUser_id())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRole(Role.USER);
        userRepository.save(user);

        trainerRepository.delete(trainer);

        return trainer;
    }
    
}
