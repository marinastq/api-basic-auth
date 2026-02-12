package br.com.marinas.basic_auth.service;

import br.com.marinas.basic_auth.jwt.JwtUtil;
import br.com.marinas.basic_auth.model.RefreshToken;
import br.com.marinas.basic_auth.request.LoginRequest;
import br.com.marinas.basic_auth.response.LoginResponse;
import br.com.marinas.basic_auth.security.AppUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;

    public LoginService(AuthenticationManager authenticationManager,
                        JwtUtil jwtUtil,
                        RefreshTokenService refreshTokenService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.refreshTokenService = refreshTokenService;
    }

    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            AppUser appUser = (AppUser) authentication.getPrincipal();

            String accessToken = jwtUtil.generateToken(appUser);

            RefreshToken refreshToken =
                    refreshTokenService.createRefreshToken(appUser.getUser().getId());

            return ResponseEntity.ok(
                    new LoginResponse(
                            accessToken,
                            "Bearer",
                            refreshToken.getToken(),
                            appUser.getUsername(),
                            appUser.getUser().getId()
                    )
            );

        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException("Usuário ou senha inválidos");
        }
    }
}
