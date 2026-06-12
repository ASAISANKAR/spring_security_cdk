package com.example.springsecurity.config;

import com.example.springsecurity.Model.Users;
import com.example.springsecurity.repo.UserREpo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Autowired
  UserREpo userREpo;


//
//  @Bean
//  public UserDetailsService userDetailsService() {
//    UserDetails user = User
//        .withUsername("sai")
//        .password(passwordEncoder().encode("sai123"))
//        .roles("ADMIN")
//        .build();
//
//    return new InMemoryUserDetailsManager(user);
//
//  }

  @Bean
  public UserDetailsService userDetailsService() {
    return username -> {
      Users user = userREpo.findByUsername(username);
      if (user == null) {
        throw new UsernameNotFoundException("User not found: " + username);
      }

      return user;
    };
  }


  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http){
    return http
        .authorizeHttpRequests(request -> request
            .requestMatchers("/").permitAll()
            .anyRequest().authenticated())
        .formLogin(Customizer.withDefaults())
        .httpBasic(Customizer.withDefaults())
        .oauth2Login(Customizer.withDefaults())
        .build();
  }

  @Bean
  public AuthenticationProvider authenticationProvider(UserDetailsService user){
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(user);
    provider.setPasswordEncoder(passwordEncoder());
    return provider;
  }


  @Bean
  public PasswordEncoder passwordEncoder() {
//    return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    return new BCryptPasswordEncoder(10);
  }

  public Users addUser(Users user)
  {
    user.setPassword(new BCryptPasswordEncoder(10).encode(user.getPassword()));
    return userREpo.save(user);
  }




}
