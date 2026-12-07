package com.fantasy.fantasy_tournament.dto.auth;

public record LoginRequest(

        String email,

        String password

) {
}