package com.jtspringproject.JtSpringProject.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.jtspringproject.JtSpringProject.models.User;
import com.jtspringproject.JtSpringProject.services.userService;

@Configuration
public class SecurityConfiguration {

    private final userService userService;

    public SecurityConfiguration(userService userService) {
        this.userService = userService;
    }

    // ✅ USER SECURITY
    @Configuration
    @Order(1)
    public static class UserSecurity {

        @Bean
        SecurityFilterChain userFilterChain(HttpSecurity http) throws Exception {

            http.authorizeHttpRequests(auth -> auth
                    .antMatchers(
                            "/login",
                            "/register",
                            "/newuserregister",
                            "/",
                            "/test",
                            "/test2",
                            "/css/**",
                            "/images/**"
                    ).permitAll()

                    // ✅ CART ALLOWED
                    .antMatchers(
                            "/addToCart/**",
                            "/cart",
                            "/profileDisplay",
                            "/logout"
                    ).hasAnyRole("USER", "ADMIN")

                    .anyRequest().authenticated()
            )

            .formLogin(login -> login
                    .loginPage("/login")
                    .loginProcessingUrl("/userloginvalidate")
                    .defaultSuccessUrl("/", true)
                    .failureUrl("/login?error=true")
            )

            .logout(logout -> logout
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/login")
                    .deleteCookies("JSESSIONID")
            )

            .csrf(csrf -> csrf.disable());

            return http.build();
        }
    }

    // ✅ SPRING SECURITY DB LOGIN
    @Bean
    UserDetailsService userDetailsService() {

        return username -> {

            User user = userService.getUserByUsername(username);

            if (user == null) {
                throw new UsernameNotFoundException("User not found");
            }

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getUsername())
                    .password(user.getPassword())  // ✅ BCrypt from DB
                    .roles(user.getRole())         // ✅ ADMIN / USER
                    .build();
        };
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

