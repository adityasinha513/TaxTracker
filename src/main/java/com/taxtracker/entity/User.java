package com.taxtracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    @Column(name = "full_name")
    private String fullName;
    @NotNull
    @Column(unique = true)
    private String email;
	@NotNull
    private String password;


	@Pattern(regexp = "^[6-9][0-9]{9}$")
    private String mobile;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL )
    private UserAddress address;

    private boolean active = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

}