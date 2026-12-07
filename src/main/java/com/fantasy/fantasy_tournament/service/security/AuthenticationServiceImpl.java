package com.fantasy.fantasy_tournament.service.security;

import com.fantasy.fantasy_tournament.domain.user.User;
import com.fantasy.fantasy_tournament.dto.auth.LoginRequest;
import com.fantasy.fantasy_tournament.dto.auth.LoginResponse;
import com.fantasy.fantasy_tournament.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl
        implements AuthenticationService {

    private final UserRepository
            userRepository;

    private final PasswordEncoder
            passwordEncoder;

    @Override
    public LoginResponse login(
            LoginRequest request
    ) {

        User user =
                userRepository
                        .findByEmail(
                                request.email()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Invalid credentials."
                                )
                        );

                if (
                !request.password()
                        .equals(
                                user.getPassword()
                        )
        ) {

            throw new RuntimeException(
                    "Invalid credentials."
            );
        }

        return new LoginResponse(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}