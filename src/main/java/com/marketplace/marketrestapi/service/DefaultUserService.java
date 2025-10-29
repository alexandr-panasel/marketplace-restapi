package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.controler.dto.UserDto;
import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.exception.UserNotFoundException;
import com.marketplace.marketrestapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DefaultUserService implements UserService{

    private final UserRepository userRepository;



    @Override
    public void createUser(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        userRepository.save(user);
    }

    @Override
    public List<User> allUser(){
        List<User> allusers = userRepository.findAll();
        return allusers;
    }

    @Override
    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException("User %s not found".formatted(id)));
    }

    @Override
    public User updateUser(Long id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            return userRepository.save(user);
        }).orElseThrow(() -> new UserNotFoundException("User %s not found".formatted(id)));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
