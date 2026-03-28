package com.action.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.action.helper.OAuthSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

@Autowired
OAuthSuccessHandler handler;
@Bean
SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

http
.csrf(csrf -> csrf.disable())

.authorizeHttpRequests(auth -> auth
.requestMatchers("/oauth2/**","/login/**").permitAll()
.anyRequest().permitAll()   // ← change here
)

.oauth2Login(oauth -> oauth
.successHandler(handler)
);

return http.build();
}
}