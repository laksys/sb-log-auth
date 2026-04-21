package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
      .csrf( csrf -> csrf.disable())
      .authorizeHttpRequests( auth -> auth
        .requestMatchers("/api").permitAll()
        .requestMatchers("/admin").hasRole("ADMIN")
        .requestMatchers("/user").hasAnyRole("USER","ADMIN")
        .anyRequest().authenticated()
      ).httpBasic(Customizer.withDefaults()).build();
  }
  @Bean
  public UserDetailsService userDetailsService() {
    UserDetails admin = User.withUsername("admin")
      .password("$2a$10$n82c91Mq6PuByug8MuYsceqHYQXbkQ.XBjfpZuGXytLKlz9eeFTsm") //abcd1234
      .roles("ADMIN","USER")
      .build();
    
    UserDetails user = User.withUsername("user")
      .password("$2a$10$x9rd30iGmgmJH2KgX0YV7O6YbV8l7b3h5W.bFPDiMhKUGZhJDLf9O") //password
      .roles("USER")
      .build();

    return new InMemoryUserDetailsManager(admin,user);
  }
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
