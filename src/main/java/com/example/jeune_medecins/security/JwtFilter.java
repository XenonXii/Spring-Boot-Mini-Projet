package com.example.jeune_medecins.security;

import com.example.jeune_medecins.repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class JwtFilter extends OncePerRequestFilter {
    private final JWTService jwtService;
    private final UserRepository userRepository;

    public JwtFilter(JWTService jwtService,UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain) throws ServletException, IOException {

            // 1. Get the Authorization header
            String authHeader = request.getHeader("Authorization");

            // 2. Check if it has a Bearer token
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7); // Remove "Bearer " part

                // 3. Validate the token
                if (jwtService.validateToken(token)) {
                    // 4. Get info from token
                    Long userId = this.jwtService.extractUserId(token);
                    String email = this.jwtService.extractEmail(token);
                    String role = this.jwtService.extractRole(token);

                    // 5. Create authentication object for Spring Security
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            email,  // principal (who is authenticated)
                            null,   // credentials (we don't need password)
                            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
                    );

                    // 6. Store authentication in Spring Security context
                    SecurityContextHolder.getContext().setAuthentication(auth);

                    // Optional: Store user ID in request for easy access
                    request.setAttribute("userId", userId);
                }
            }

            // 7. Continue with the request
            filterChain.doFilter(request, response);
        }



}
