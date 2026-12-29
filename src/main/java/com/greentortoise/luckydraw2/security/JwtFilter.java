package com.greentortoise.luckydraw2.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@SuppressWarnings ("unchecked")
public class JwtFilter extends OncePerRequestFilter{
    private final Jwt jwt;
    public JwtFilter(Jwt jwt){
        this.jwt = jwt;
    }

    protected void doFilterInternal(HttpServletRequest req,HttpServletResponse resp,FilterChain f)
    throws IOException , ServletException{
        String token = null;
        String header = req.getHeader("Authorization");
        if(header!=null && header.startsWith("Bearer ")){
            token = header.substring(7);
        }
        if(token!=null){
            try{
                Claims claim = jwt.prase(token);
                String name = claim.getSubject();
                List<String> roles = claim.get("roles",List.class);
                List<SimpleGrantedAuthority> auth = roles.stream().map(SimpleGrantedAuthority::new).toList();
                UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(name, null, auth);
                SecurityContextHolder.getContext().setAuthentication(authtoken);
            }catch(Exception e){
                log.error("Fail to prase token:"+e.getMessage());
                SecurityContextHolder.clearContext();
            }
        }
        f.doFilter(req, resp);
    }
}
