package com.taxtracker.service;

import org.springframework.stereotype.Service;

import com.taxtracker.entity.UserSession;
import com.taxtracker.exception.CustomException;
import com.taxtracker.repository.UserSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {

    private final UserSessionRepository sessionRepository;

    @Override
    public void logout(String sessionToken) {

        UserSession session = sessionRepository
                .findBySessionTokenAndActiveTrue(sessionToken)
                .orElseThrow(() -> new CustomException("auth.session.invalid"));

        session.setActive(false);
        session.setLogoutTime(java.time.LocalDateTime.now());

        sessionRepository.save(session);
    }
}

