package com.css.home.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.css.home.entity.SiteUser;

public interface UserRepository extends JpaRepository<SiteUser, Long> {
	Optional<SiteUser> findByUsername(String username);
}
