package com.taxtracker.repository;

import java.util.Optional;


import org.springframework.data.repository.CrudRepository;

import com.taxtracker.entity.UserSession;

public interface UserSessionRepository extends CrudRepository<UserSession, Long> {

    Optional<UserSession> findBySessionTokenAndActiveTrue(String sessionToken);

    Optional<UserSession> findByUserIdAndActiveTrue(Long userId);
}