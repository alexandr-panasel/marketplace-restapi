package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.controler.dto.UserDto;
import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DefaultUserService implements UserService{

    private final UserRepository userRepository;



    @Override
    public void create(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        userRepository.save(user);
    }

    @Override
    public List<User> allUser(){
        List<User> pidarii = userRepository.findAll();
        return pidarii;
    }
}
