package br.com.marinas.basic_auth.service;

import br.com.marinas.basic_auth.exception.RefreshTokenException;
import br.com.marinas.basic_auth.jwt.JwtUtil;
import br.com.marinas.basic_auth.model.RefreshToken;
import br.com.marinas.basic_auth.model.User;
import br.com.marinas.basic_auth.repository.RefreshtokenRepository;
import br.com.marinas.basic_auth.repository.UserRepository;
import br.com.marinas.basic_auth.response.RefreshTokenResponse;
import br.com.marinas.basic_auth.security.UserAuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshtokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private JwtUtil jwtUtil;
    private final UserAuthenticationService userAuthenticationService;

    public RefreshTokenService(RefreshtokenRepository refreshTokenRepository,
                               UserRepository userRepository,
                               JwtUtil jwtUtil,
                               UserAuthenticationService userAuthenticationService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.userAuthenticationService = userAuthenticationService;
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken createRefreshToken(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuário não encontrado"));

        RefreshToken refreshToken = new RefreshToken(
                user,
                UUID.randomUUID().toString(),
                Instant.now().plusSeconds(120) // 2 minutos
        );

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpirationTime().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Refresh token expirado");
        }
        return token;
    }

    @Transactional
    public int deleteByUser(User user) {
        return refreshTokenRepository.deleteTokenByUser(user);
    }

    public RefreshTokenResponse generateNewAccessToken(String requestToken) {

        RefreshToken refreshToken = findByToken(requestToken)
                .map(this::verifyExpiration)
                .orElseThrow(() ->
                        new RefreshTokenException("Refresh token inválido ou expirado"));

        User user = refreshToken.getUser();

        UserDetails userDetails =
                userAuthenticationService.loadUserByUsername(user.getUsername());

        String token = jwtUtil.generateToken(userDetails);

        return new RefreshTokenResponse(token, requestToken, "Bearer");
    }
}
