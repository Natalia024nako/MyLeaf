package com.example.myleaf.myleaf.service;


import com.example.myleaf.myleaf.entity.User1;
import com.example.myleaf.myleaf.repository.UserRepository;

import org.h2.engine.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired

    private UserRepository userRepository;

    public List<User1> findAll(){
        return userRepository.findAll();
    }

    public User1 findById (Long id){
        return userRepository.findById(id).orElse(null);
    }
    public void save (User1 user){
        userRepository.save(user);
    }
    public void delete (User1 user){
        userRepository.delete(user);
    }
}
