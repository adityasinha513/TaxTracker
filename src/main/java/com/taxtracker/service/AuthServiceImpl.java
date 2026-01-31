
package com.taxtracker.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.taxtracker.dto.request.LoginRequest;
import com.taxtracker.dto.request.RegisterRequest;
import com.taxtracker.dto.response.AuthResponse;
import com.taxtracker.entity.User;
import com.taxtracker.entity.UserAddress;
import com.taxtracker.entity.UserSession;
import com.taxtracker.exception.CustomException;
import com.taxtracker.repository.UserRepository;
import com.taxtracker.repository.UserSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserSessionRepository sessionRepository;

    public AuthServiceImpl(UserRepository userRepository,
                           UserSessionRepository sessionRepository) {
        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("auth.invalid.credentials"));

        if (!request.getPassword().equals(user.getPassword())) {
            throw new CustomException("auth.invalid.credentials");
        }

        sessionRepository.findByUserIdAndActiveTrue(user.getId())
                .ifPresent(s -> {
                    s.setActive(false);
                    sessionRepository.save(s);
                });

        UserSession session = new UserSession();
        session.setSessionToken(UUID.randomUUID().toString());
        session.setUser(user);

        sessionRepository.save(session);

        AuthResponse response = new AuthResponse();
        response.setUserId(user.getId());
        response.setName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setSessionToken(session.getSessionToken());

        return response;
    }

    @Override
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new CustomException("auth.email.exists");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setMobile(request.getMobile());

        UserAddress address = new UserAddress();
        address.setHouseNo(request.getHouseNo());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setUser(user);

        user.setAddress(address);

        userRepository.save(user);
    }

    @Override
    public void logout(String sessionToken) {

        UserSession session = sessionRepository
                .findBySessionTokenAndActiveTrue(sessionToken)
                .orElseThrow(() -> new CustomException("auth.session.invalid"));

        session.setActive(false);
        sessionRepository.save(session);
    }
}