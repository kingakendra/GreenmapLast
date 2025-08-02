package com.example.green_map.security.filter;

import com.example.green_map.security.exceptions.InvalidJwtTokenException;
import com.example.green_map.security.service.JwtService;
import com.example.green_map.security.service.TokenBlacklistService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import io.jsonwebtoken.Claims;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class JwtAuthFilterTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private TokenBlacklistService tokenBlacklistService;

    @Mock
    private FilterChain filterChain;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private UserDetails userDetails;

    @Mock
    private Claims claims;

    private JwtAuthFilter jwtAuthFilter;

    @BeforeEach
    void setUp() {
        jwtAuthFilter = new JwtAuthFilter(jwtService, userDetailsService, tokenBlacklistService);
        SecurityContextHolder.clearContext();
    }

    @Test
    void shouldSkipFilterForAuthPath() throws Exception {
        // Given
        given(request.getServletPath()).willReturn("/api/auth/login");

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(filterChain).doFilter(request, response);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldSkipFilterWhenNoAuthHeader() throws Exception {
        // Given
        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn(null);

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(filterChain).doFilter(request, response);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldSkipFilterWhenHeaderDoesNotStartWithBearer() throws Exception {
        // Given
        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn("Basic abc");

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(filterChain).doFilter(request, response);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldReturnUnauthorizedIfTokenIsRevoked() throws Exception {
        // Given
        String token = "revoked.jwt.token";
        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn("Bearer " + token);
        given(tokenBlacklistService.isTokenRevoked(token)).willReturn(true);

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldReturnUnauthorizedWhenExtractUsernameThrowsException() throws Exception {
        // Given
        String token = "invalid.jwt.token";
        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn("Bearer " + token);
        given(tokenBlacklistService.isTokenRevoked(token)).willReturn(false);
        given(jwtService.extractUsername(token)).willThrow(
                new InvalidJwtTokenException("Invalid token", new RuntimeException("signature invalid"))
        );

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldNotAuthenticateWhenTokenInvalid() throws Exception {
        // Given
        String token = "invalid.jwt.token";
        String username = "user";
        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn("Bearer " + token);
        given(tokenBlacklistService.isTokenRevoked(token)).willReturn(false);
        given(jwtService.extractUsername(token)).willReturn(username);
        given(userDetailsService.loadUserByUsername(username)).willReturn(userDetails);
        given(jwtService.isTokenValid(token, userDetails)).willReturn(false);

        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(filterChain).doFilter(request, response);
        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void shouldAuthenticateWhenValidToken() throws Exception {
        // Given
        String token = "valid.jwt.token";
        String username = "testuser";
        String role = "USER";

        given(request.getServletPath()).willReturn("/api/poi/1");
        given(request.getHeader("Authorization")).willReturn("Bearer " + token);
        given(tokenBlacklistService.isTokenRevoked(token)).willReturn(false);
        given(jwtService.extractUsername(token)).willReturn(username);
        given(userDetailsService.loadUserByUsername(username)).willReturn(userDetails);
        given(jwtService.isTokenValid(token, userDetails)).willReturn(true);
        given(jwtService.extractAllClaims(token)).willReturn(claims);
        given(claims.get("role", String.class)).willReturn(role);
        given(userDetails.getUsername()).willReturn(username);


        // When
        jwtAuthFilter.doFilter(request, response, filterChain);

        // Then
        verify(filterChain).doFilter(request, response);
        assertNotNull(SecurityContextHolder.getContext().getAuthentication());
        assertEquals(username, SecurityContextHolder.getContext().getAuthentication().getName());
        assertTrue(SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_" + role)));
    }
}
