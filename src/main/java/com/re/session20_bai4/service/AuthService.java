package com.re.session20_bai4.service;

import com.re.session20_bai4.respository.StudentRepository;
import com.re.session20_bai4.respository.StudentTokenRepository;
import com.re.session20_bai4.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final StudentRepository studentRepository;

    private final StudentTokenRepository tokenRepository;

    public AuthResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String accessToken =
                jwtService.generateAccessToken(
                        request.getEmail()
                );

        String refreshToken =
                jwtService.generateRefreshToken(
                        request.getEmail()
                );

        Student student =
                studentRepository.findByEmail(
                        request.getEmail()
                ).orElseThrow();

        tokenRepository.save(
                StudentToken.builder()
                        .tokenString(refreshToken)
                        .revoked(false)
                        .expired(false)
                        .student(student)
                        .build()
        );

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }
}