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
      .password("{noop}password")
      .roles("ADMIN","USER")
      .build();
    
    UserDetails user = User.withUsername("user")
      .password("{noop}password")
      .roles("USER")
      .build();

    return new InMemoryUserDetailsManager(admin,user);
  }
}
