package com.fantasy.fantasy_tournament.dto.auth;

public record LoginResponse(

        Long userId,

        String email,

        String role

) {
}