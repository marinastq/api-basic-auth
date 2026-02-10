package br.com.marinas.basic_auth.security;

import br.com.marinas.basic_auth.repository.UserRepository;
import br.com.marinas.basic_auth.service.UserService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserAuthenticationService implements UserDetailsService {

    private final UserService userService;

    public UserAuthenticationService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        br.com.marinas.basic_auth.model.User user = userService.findByUsername(username);

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // já criptografada
                .roles("USER")
                .build();
    }
}
