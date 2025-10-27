package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.controler.dto.UserDto;
import com.marketplace.marketrestapi.entity.User;

import java.util.List;

public interface UserService {

     void create (UserDto userDto);

     List<User> allUser();
}
