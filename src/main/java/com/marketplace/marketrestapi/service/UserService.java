package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.controler.dto.UserDto;
import com.marketplace.marketrestapi.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

     void createUser (UserDto userDto);

     List<User> allUser();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

}
