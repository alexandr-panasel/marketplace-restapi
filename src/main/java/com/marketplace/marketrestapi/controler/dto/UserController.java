package com.marketplace.marketrestapi.controler.dto;

import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.repository.UserRepository;
import com.marketplace.marketrestapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody UserDto userDto){
        userService.create(userDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> alluser() {
       List<User> users = userService.allUser();
       return new ResponseEntity<>(users,HttpStatus.OK);
    }

}
