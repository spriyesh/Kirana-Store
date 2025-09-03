package com.Pratyagra.User_Service.Configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig  {




    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        var u = org.springframework.security.core.userdetails.User
                .withUsername("test")
                .password(encoder.encode("test"))
                .build();
        return new InMemoryUserDetailsManager(u);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity sec) throws Exception {
        sec.csrf(csrf->csrf.disable()).
                authorizeHttpRequests((auth)->auth.requestMatchers("/user/updateUser","/user/deleteUser/**").authenticated()
                .requestMatchers("/user/login","/user/register").permitAll().anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults());


        return sec.build();
    }

}
