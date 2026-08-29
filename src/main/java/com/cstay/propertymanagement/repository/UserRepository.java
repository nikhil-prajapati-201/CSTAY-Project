package com.cstay.propertymanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cstay.propertymanagement.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmail(String email);
	Optional<User> findByEmail(String email);
//	
//	boolean existsByEmail(String email);
//	Optional<User> findByEmail(String email);
}
