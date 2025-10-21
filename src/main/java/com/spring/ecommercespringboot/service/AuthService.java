package com.spring.ecommercespringboot.service;

import com.spring.ecommercespringboot.payload.AuthenticationResult;
import com.spring.ecommercespringboot.payload.UserResponse;
import com.spring.ecommercespringboot.security.request.LoginRequest;
import com.spring.ecommercespringboot.security.request.SignupRequest;
import com.spring.ecommercespringboot.security.response.MessageResponse;
import com.spring.ecommercespringboot.security.response.UserInfoResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(@Valid SignupRequest signupRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

    UserResponse getAllSellers(Pageable pageDetails);
}
