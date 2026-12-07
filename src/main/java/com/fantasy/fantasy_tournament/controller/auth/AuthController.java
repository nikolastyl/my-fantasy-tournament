package com.fantasy.fantasy_tournament.controller.auth;

import com.fantasy.fantasy_tournament.dto.auth.LoginRequest;
import com.fantasy.fantasy_tournament.dto.auth.LoginResponse;
import com.fantasy.fantasy_tournament.service.security.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService
            authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {

        return ResponseEntity.ok(
                authenticationService.login(
                        request
                )
        );
    }
}