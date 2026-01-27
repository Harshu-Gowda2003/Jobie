package com.jobie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HelpDesk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long helpId;
    private Long userId;
    private String notificationText;
    private LocalDate date;
    private LocalTime time;
}
