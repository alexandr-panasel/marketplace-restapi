package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.entity.User;

import java.util.List;

public interface UserService {

     void createUser (User user);

     List<User> allUser();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

}
