package br.com.marinas.basic_auth.response;

import java.io.Serializable;

public class LoginResponse implements Serializable {
    private final String jwtToken;
    private String type = "Bearer";
    private String refreshToken;
    private String username;
    private Long id;

    public LoginResponse(String jwtToken, String type, String refreshToken, String username, Long id) {
        this.jwtToken = jwtToken;
        this.type = type;
        this.refreshToken = refreshToken;
        this.username = username;
        this.id = id;
    }


    public String getJwtToken() {
        return jwtToken;
    }

    public String getType() {
        return type;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getUsername() {
        return username;
    }

    public Long getId() {
        return id;
    }
}
