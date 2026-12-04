package com.css.home.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.CorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(csrf -> csrf.disable())
			.cors(org.springframework.security.config.Customizer.withDefaults())
			.authorizeHttpRequests(auth -> auth
				    .requestMatchers(
				        "/api/auth/signup",
				        "/api/auth/login",
				        "/api/auth/logout",
				        "/api/auth/me",
				        "/swagger-ui/**",
				        "/swagger-ui.html",
				        "/v3/api-docs/**"
				    ).permitAll()
				    .anyRequest().authenticated()
				)
			.formLogin(login -> login
				.loginProcessingUrl("/api/auth/login") //로그인 요청 등록
				.usernameParameter("username")
				.passwordParameter("password")
				.successHandler((req, res, auth) -> res.setStatus(HttpServletResponse.SC_OK))
				.failureHandler((req, res, auth)-> res.setStatus(HttpServletResponse.SC_UNAUTHORIZED))
				
			)
			.logout(logout -> logout
				.logoutUrl("/api/auth/logout")
				.logoutSuccessHandler((req, res, auth) -> res.setStatus(HttpServletResponse.SC_OK))			
			);
		
		return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration =
	            new CorsConfiguration();

	    configuration.setAllowedOrigins(
	            List.of("http://localhost:3000")
	    );

	    configuration.setAllowedMethods(
	            List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
	    );

	    configuration.setAllowedHeaders(
	            List.of("*")
	    );

	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration("/**", configuration);

	    return source;
	}
	
}
