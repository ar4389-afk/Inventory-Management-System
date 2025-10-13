package com.inventory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/index.html", "/css/**", "/js/**", "/**/*.html").permitAll()
                .requestMatchers("/api/users/**").hasRole("ADMIN")
                .requestMatchers("/api/dashboard/**").hasAnyRole("ADMIN", "MANAGER", "STAFF")
                .requestMatchers("/api/products/**").hasAnyRole("ADMIN", "MANAGER", "STAFF")
                .requestMatchers("/api/categories/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers("/api/suppliers/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers("/api/purchases/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers("/api/sales/**").hasAnyRole("ADMIN", "MANAGER", "STAFF")
                .requestMatchers("/api/warehouses/**").hasAnyRole("ADMIN", "MANAGER")
                .requestMatchers("/api/stock-alerts/**").hasAnyRole("ADMIN", "MANAGER", "STAFF")
                .requestMatchers("/api/reports/**").hasAnyRole("ADMIN", "MANAGER")
                .anyRequest().authenticated()
            )
            .httpBasic()
            .and()
            .formLogin(form -> form
                .loginPage("/login.html")
                .defaultSuccessUrl("/index.html", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login.html")
                .permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
