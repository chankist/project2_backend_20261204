package com.css.home.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.css.home.entity.SiteUser;
import com.css.home.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name="회원 관리 API", description = "회원을 관리하는 API 컨트롤러")
public class UserController {
	
	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	
	
	@PostMapping("/signup")
	@Operation(
			summary = "새로운 회원을 생성하는 api",
			description = "새로운 회원 가입을 위한 API"
		)	
	public SiteUser userCreate(@RequestBody SiteUser user) {
		
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userService.userCreate(user);
	}
	
	
	@GetMapping("/me")
	@Operation(
			summary = "현재 로그인 중인 사용자의 username을 조회하는 api",
			description = "(ex : {username:tiger} ) 형태로 로그인 중인 사용자 이름 조회"
		)	
	public ResponseEntity<?> me(Authentication auth) {
		return ResponseEntity.ok(Map.of("username", auth.getName()));
		
	}
	
	
}