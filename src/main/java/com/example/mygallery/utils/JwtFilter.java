package com.example.mygallery.utils;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.mygallery.Dto.UserDto;
import com.example.mygallery.entity.User;
import com.example.mygallery.security.Jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    // protected HashSet<String> goPaths = new HashSet<>(Arrays.asList("/home"));
    protected HashSet<String> goPaths = new HashSet<>(Arrays.asList("/makegallery","/mygalleries","/updategallery","/galleryimages","/saveimage"));

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        if (!goPaths.contains(request.getServletPath())) {
            filterChain.doFilter(request, response);
        } else {
            String token;

            try {
                token = request.getHeader("Authorization").split(" ")[1];
            } catch (Exception e) {
                response.sendError(400, "token not found");
                return;
            }

            try {
                UserDto user = Jwt.decypt(token);
                request.setAttribute("user", user);
                filterChain.doFilter(request, response);
            } catch (Exception e) {
                System.out.println(e);
                response.sendError(498, "invalid token");
                return;
            }
        }

    }

}
