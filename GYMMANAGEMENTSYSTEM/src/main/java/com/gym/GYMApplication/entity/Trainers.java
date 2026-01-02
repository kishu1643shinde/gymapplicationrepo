package com.gym.GYMApplication.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "trainers")
@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates no-args constructor
@AllArgsConstructor // Generates all-args constructor
public class Trainers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int trainer_id;

    @Column(nullable = false)
    private int user_id;

    @Column(length = 100)
    private String experience;

    @Column(length = 100)
    private String specialization;
}
