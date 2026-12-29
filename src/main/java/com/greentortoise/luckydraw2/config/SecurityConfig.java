package com.greentortoise.luckydraw2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.greentortoise.luckydraw2.security.JwtFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
@SuppressWarnings ("null")
public class SecurityConfig {
    private final JwtFilter jwtfilter;
    public SecurityConfig(JwtFilter jwtfilter){
        this.jwtfilter = jwtfilter;
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement((s)->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((req, resp, e) -> {
                    resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    resp.setContentType("application/json;charset=UTF-8");
                    resp.getWriter().write("{\"code\":\"401\",\"message\":\"Unauthorized\",\"o\":null}");
                })
                .accessDeniedHandler((req, resp, e) -> {
                    resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    resp.setContentType("application/json;charset=UTF-8");
                    resp.getWriter().write("{\"code\":\"403\",\"message\":\"Forbidden\",\"o\":null}");
                })
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/manu.html","/error","/login/**","/character/**","/usercharacter/**","/resource/**","/draw/**","/test/**","/main/**","/Setting/**","/**/*.js","/**/*.css").permitAll()
                .requestMatchers("/auth/user").hasAnyRole("ADMIN","USER")
                .requestMatchers("/auth/admin").hasRole("ADMIN")
                .anyRequest().authenticated()
            ).addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }
}
