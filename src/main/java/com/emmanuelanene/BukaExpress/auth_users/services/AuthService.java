package com.emmanuelanene.BukaExpress.auth_users.services;

import com.emmanuelanene.BukaExpress.auth_users.dtos.LoginRequest;
import com.emmanuelanene.BukaExpress.auth_users.dtos.LoginResponse;
import com.emmanuelanene.BukaExpress.auth_users.dtos.RegistrationRequest;
import com.emmanuelanene.BukaExpress.response.Response;

public interface AuthService {
    Response<?> register(RegistrationRequest registrationRequest);
    Response<LoginResponse> login(LoginRequest loginRequest);
}
