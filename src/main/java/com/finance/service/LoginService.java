package com.finance.service;

import com.finance.domain.entity.Users;
import com.finance.dto.UserDto;
import com.finance.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LoginService {

    UserRepo userRepo;
    LoginService(UserRepo userRepo){
        this.userRepo = userRepo;
    }
    public void save(UserDto userDto){
        Users user = new Users();
        user.setCreated_at(LocalDate.now());
        user.setUpdated_at(LocalDate.now());
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setUsername(userDto.username());
        user.setPassword_hash(userDto.password());

        userRepo.save(user);
    }
}
