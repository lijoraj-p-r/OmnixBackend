package com.omnix.app.repositoryies;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.omnix.app.entityies.JWTToken;

public interface JWTTokenRepository extends JpaRepository<JWTToken, Integer> {
 // Custom query to find tokens by user ID
    @Query("SELECT t FROM JWTToken t WHERE t.user.userId = :userId")
    JWTToken findByUserId(@Param("userId") int userId);
    
    // Custom query to find a token by the token string (returns Optional)
    @Query("SELECT t FROM JWTToken t WHERE t.token = :token")
    Optional<JWTToken> findByToken(@Param("token") String token);

}