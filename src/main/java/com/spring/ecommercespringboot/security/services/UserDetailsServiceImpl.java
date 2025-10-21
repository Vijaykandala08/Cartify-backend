package com.spring.ecommercespringboot.security.services;

import com.spring.ecommercespringboot.model.User;
import com.spring.ecommercespringboot.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    UserRepository userRepository; // it will  help us interact with user database

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username)
                .orElseThrow(()->
                        new UsernameNotFoundException("User Not Found With username: " + username));
        System.out.println("✅ Found user with encoded password: " + user.getPassword());

        return UserDetailsImpl.build(user);
    }
}
