package com.shehnaz.service;

import com.shehnaz.model.Users;
import com.shehnaz.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public Users registerUser(Users users){

        return userRepo.save(users);
    }
}
