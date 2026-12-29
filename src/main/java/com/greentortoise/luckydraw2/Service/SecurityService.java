package com.greentortoise.luckydraw2.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.greentortoise.luckydraw2.Entity.User;
import com.greentortoise.luckydraw2.Repository.LoginMapper;
@Service
public class SecurityService implements UserDetailsService{
    private final LoginMapper mapper;
    public SecurityService(LoginMapper mapper){
        this.mapper = mapper;
    }
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User user = mapper.findUserByName(username);
        if(user==null){throw new UsernameNotFoundException("Could not find the user");}
        String role = mapper.getRole(user.getId());
        Boolean frozen = mapper.isFrozen(user.getId());
        return org.springframework.security.core.userdetails.User.withUsername(username)
            .password(user.getPassword())
            .roles(role.replace("ROLE_", ""))
            .disabled(Boolean.TRUE.equals(frozen))
            .build();
    }
}
