package com.rammar.spring_boot_rest.service;

import com.rammar.spring_boot_rest.repo.UserRepo;
import com.rammar.spring_boot_rest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

//    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    @Autowired
    private PasswordEncoder encoder;

    public User saveUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}
