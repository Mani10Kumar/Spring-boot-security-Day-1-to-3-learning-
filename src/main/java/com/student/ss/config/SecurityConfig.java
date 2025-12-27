package com.student.ss.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	  @Bean
	    public UserDetailsService userDetailsService() {

	        UserDetails user = User.withUsername("user")
	                .password(passwordEncoder().encode("1234"))
	                .roles("USER")
	                .build();

	        UserDetails admin = User.withUsername("admin")
	                .password(passwordEncoder().encode("1234"))
	                .roles("ADMIN")
	                .build();

	        return new InMemoryUserDetailsManager(user, admin);
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	                .csrf(csrf -> csrf.disable())
	                .authorizeHttpRequests(auth -> auth
	                		.requestMatchers(
	                				 "/v3/api-docs/**",
	                				 "/swagger-ui/**",
	                				 "/swagger-ui.html",
	                				 "/swagger-resources/**",
	                				 "/webjars/**"
	                				).permitAll()
	                	    .requestMatchers("/", "/public").permitAll()
	                	    .requestMatchers("/admin").hasRole("ADMIN")
	                	    .requestMatchers("/user").hasRole("USER")
	                	    .anyRequest().authenticated()
	                	)
	                .formLogin(form -> form
	                        .permitAll()
	                )
	                .logout(logout -> logout.permitAll());

	        return http.build();
	    }
}
