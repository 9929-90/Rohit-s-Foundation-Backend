package com.rohit.blog.config;

import com.rohit.blog.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        String token = null;
        String username = null;

        // Check if Authorization header exists and starts with "Bearer "
        if (header != null && header.startsWith("Bearer ")) {
            token = header.substring(7);

            // Additional validation: check if token is not empty after extraction
            if (token.trim().isEmpty()) {
                logger.warn("Empty JWT token found after Bearer prefix");
                filterChain.doFilter(request, response);
                return;
            }

            // Validate token format before trying to parse
            if (!isValidJwtFormat(token)) {
                logger.warn("Invalid JWT format: {}", token);
                filterChain.doFilter(request, response);
                return;
            }

            try {
                // First validate the token, then extract username
                if (jwtService.validateToken(token)) {
                    username = jwtService.getUsernameFromToken(token);
                } else {
                    logger.warn("Invalid JWT token");
                }
            } catch (Exception e) {
                logger.error("JWT Token validation error: {}", e.getMessage(), e);
                // Continue with the filter chain without setting authentication
            }
        }

        // Set authentication if username is extracted and no authentication exists
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(username, null,
                            Collections.emptyList());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

        filterChain.doFilter(request, response);
    }

    /**
     * Check if the token has valid JWT format (should contain exactly 2 dots)
     */
    private boolean isValidJwtFormat(String token) {
        if (token == null || token.trim().isEmpty()) {
            return false;
        }

        // JWT should have exactly 2 dots separating 3 parts
        long dotCount = token.chars().filter(ch -> ch == '.').count();
        return dotCount == 2;
    }
}