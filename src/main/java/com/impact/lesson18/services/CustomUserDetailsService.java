package com.impact.lesson18.services;

import com.impact.lesson18.Entity.UserCredentials;
import com.impact.lesson18.Repository.CredentialsRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final CredentialsRepository credentialsRepository;

    public CustomUserDetailsService(CredentialsRepository credentialsRepository){
        this.credentialsRepository = credentialsRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {
        UserCredentials credentials = credentialsRepository.findByUsername(username)
                .orElseThrow(() -> new  UsernameNotFoundException("User not found!"));
        return org.springframework.security.core.userdetails.User.builder()
                .username(credentials.getUsername())
                .password(credentials.getPasswordHash())
                .roles("USER")
                .build();
    }
    @Bean
    public UserDetailsService userDetailsService(CustomUserDetailsService service) {
        return service;
    }

}
