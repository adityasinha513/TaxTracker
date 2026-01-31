package com.taxtracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user_sessions")
public class UserSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "session_token",unique = true)
    private String sessionToken;

    private LocalDateTime loginTime = LocalDateTime.now();
    private LocalDateTime logoutTime;

    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

  
}