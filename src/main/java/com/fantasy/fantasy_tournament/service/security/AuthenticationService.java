package com.fantasy.fantasy_tournament.service.security;

import com.fantasy.fantasy_tournament.dto.auth.LoginRequest;
import com.fantasy.fantasy_tournament.dto.auth.LoginResponse;

public interface AuthenticationService {

    LoginResponse login(
            LoginRequest request
    );
}