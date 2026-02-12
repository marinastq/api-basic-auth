package br.com.marinas.basic_auth.controller;

import br.com.marinas.basic_auth.jwt.JwtUtil;
import br.com.marinas.basic_auth.model.User;
import br.com.marinas.basic_auth.request.LoginRequest;
import br.com.marinas.basic_auth.request.RefreshTokenRequest;
import br.com.marinas.basic_auth.response.RefreshTokenResponse;
import br.com.marinas.basic_auth.security.UserAuthenticationService;
import br.com.marinas.basic_auth.service.LoginService;
import br.com.marinas.basic_auth.service.RefreshTokenService;
import br.com.marinas.basic_auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import br.com.marinas.basic_auth.model.RefreshToken;
import org.springframework.web.server.ResponseStatusException;


@RestController
public class UserController {
    UserService userService;
    LoginService loginService;
    RefreshTokenService refreshTokenService;

    public UserController(
            UserService userService,
            LoginService loginService,
            RefreshTokenService refreshTokenService) {
        this.userService = userService;
        this.loginService = loginService;
        this.refreshTokenService = refreshTokenService;
    }

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    @PostMapping("/users")
    public User createUser(@RequestBody User user){
        log.info("criando um novo usuário com as infos : [{}]", user);
        return this.userService.save(user);
    }

    @PostMapping("/api/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) throws Exception {
        log.info("usuário [{}] fazendo login", loginRequest.getUsername());
        return loginService.login(loginRequest);
    }

    @PostMapping("/refreshtoken")
    public ResponseEntity<RefreshTokenResponse> refreshtoken(
            @RequestBody RefreshTokenRequest request) {

        log.info("Solicitação de refresh token");

        RefreshTokenResponse response =
                refreshTokenService.generateNewAccessToken(request.getRefreshToken());

        return ResponseEntity.ok(response);
    }


    /*@PostMapping("/refreshtoken")
    public ResponseEntity<?> refreshtoken( @RequestBody RefreshTokenRequest request) {


        log.info("Solicitação de criação de refresh token para o token [{}]", request);

        return refreshTokenService.findByToken(request.getRefreshToken())
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {

                    UserDetails userDetails =
                            userAuthenticationService.loadUserByUsername(user.getUsername());

                    String token = jwtUtil.generateToken(userDetails);

                    log.info("refresh token gerado com sucesso para usuário [{}]", user.getUsername());

                    return ResponseEntity.ok(
                            new RefreshTokenResponse(token, request.getRefreshToken(), "Bearer")
                    );
                })
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Refresh token inválido ou expirado"
                        ));
    }
     */
}
