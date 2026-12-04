package com.css.home.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.css.home.entity.SiteUser;
import com.css.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	
	//아이디로 유저 정보 가져오기
	public SiteUser getUser(Long id) {
		return userRepository.findById(id).orElse(null);
	}
	
	//유저 회원 가입하기
	public SiteUser userCreate(SiteUser user) {
		return userRepository.save(user);
	}
	
	//username으로 회원 정보 가져오기
	public SiteUser getUserInfo(String username) {
		return userRepository.findByUsername(username).orElseThrow(
				()->new UsernameNotFoundException("사용자를 찾을수 없습니다.")
				);
				
	}
	
}
