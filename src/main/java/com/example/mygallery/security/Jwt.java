package com.example.mygallery.security;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import com.example.mygallery.Dto.UserDto;
import com.example.mygallery.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import tools.jackson.databind.ObjectMapper;

public class Jwt {
    public static SecretKey key = Keys.hmacShaKeyFor(new String("secret_key_i_came_i_saw_i_conquered_this_is_sufficient_enough_my_boi").getBytes());

    public static String encrypt(UserDto user) {
        new Date();
		String jwt = Jwts.builder().subject(new ObjectMapper().writeValueAsString(user)).signWith(key).expiration(Date.from(Instant.now().plusSeconds(7*24*60*60))).compact();
        return jwt;
    }

    public static UserDto decypt(String jws) {
        String userStr = Jwts.parser().verifyWith(key).build().parseSignedClaims(jws).getPayload().getSubject();
        UserDto user = new ObjectMapper().readValue(userStr, UserDto.class);
        return user;
    }

}
