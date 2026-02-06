package com.digital.app.userrepositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.digital.app.entites.JWTToken;

import jakarta.transaction.Transactional;
@Repository
public interface JWTTokenRepository  extends JpaRepository<JWTToken, Integer>{
	// Custom query to find tokens by user ID
	@Query("SELECT t FROM JWTToken t WHERE t.user.userId = :userId")
	public JWTToken findByUserId(int userId);
	public Optional<JWTToken> findByToken(String token);
	// Custom query to delete tokens by user ID
	@Modifying
	@Transactional
	@Query("DELETE FROM JWTToken t WHERE t.user.userId = :userId")
	void deleteByUserld(int userId);
}
