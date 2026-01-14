package com.airesume.backend.service;

import com.airesume.backend.dto.AuthResponse;
import com.airesume.backend.dto.RegisterRequest;
import com.airesume.backend.exception.ResourceExistsException;
import com.airesume.backend.model.User;
import com.airesume.backend.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserRepository userRepository;

    public AuthResponse register(RegisterRequest request){
        log.info("Inside AuthService : register() {}" , request);
       if(userRepository.existsByEmail(request.getEmail())){
           throw new ResourceExistsException("User Already Exist with this Email");
       }

      User newUser = toEntity(request);
       userRepository.save(newUser);

                //TODO send verification email

       return toResponse(newUser);
    }


    private AuthResponse toResponse(User newUser){
       return AuthResponse.builder()
                .id(newUser.getId())
                .name(newUser.getName())
                .email(newUser.getEmail())
                .profileImageUrl(newUser.getProfileImageUrl())
                .emailVerified(newUser.isEmailVerified())
                .subscriptionPlan(newUser.getSubscriptionPlan())
                .createdAt(newUser.getCreatedAt())
                .updatedAt(newUser.getUpdatedAt())
                .build();
    }


    private User toEntity(RegisterRequest request){
      return  User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .profileImageUrl(request.getProfileImageUrl())
                .subscriptionPlan("Basic")
                .emailVerified(false)
                .verificationToken(UUID.randomUUID().toString())
                .verificationExpires(LocalDateTime.now().plusHours(24))
                .build();
    }
}
