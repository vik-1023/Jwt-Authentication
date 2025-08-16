package com.jwt.auth.example.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwt.auth.example.entity.UserInfo;


@Repository
public interface UserInfoRepo extends JpaRepository<UserInfo, Long>{

	Optional<UserInfo>findByUsername(String username);
	
}
