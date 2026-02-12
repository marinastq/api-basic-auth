package br.com.marinas.basic_auth.repository;

import br.com.marinas.basic_auth.model.RefreshToken;
import br.com.marinas.basic_auth.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface RefreshtokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    @Modifying //modifica uma operacao
    @Transactional
    int deleteTokenByUser(User user);

}
