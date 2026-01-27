package com.jobie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobSekerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seekerId;
    private Long userId;
    private String userName;
    private String gender;
    private String education;
    private String disabilitytype;
    private String location;
    private String phone;
    private String skill;
    private String profilestatus;
}
