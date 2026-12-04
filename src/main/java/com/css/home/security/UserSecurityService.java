package com.css.home.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.css.home.entity.SiteUser;
import com.css.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserSecurityService implements UserDetailsService{

	private final UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		SiteUser user = userRepository.findByUsername(username).orElseThrow(
				() -> new UsernameNotFoundException("사용자를 찾을 수 없습니다.")
				);
		
		return User.withUsername(user.getUsername())
				.password(user.getPassword())
				.authorities("USER")
				.build();
	}
}
