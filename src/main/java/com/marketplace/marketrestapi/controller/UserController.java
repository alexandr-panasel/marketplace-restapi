package com.marketplace.marketrestapi.controller;

import com.marketplace.marketrestapi.entity.Role;
import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

  private final UserService userService;

  @PostMapping
  public ResponseEntity<UserResponse> createUser(@RequestBody @Valid final UserRequest request) {
    final User user = new User();
    user.setUsername(request.username());
    user.setEmail(request.email());
    this.userService.createUser(user);
    final UserResponse response =
        new UserResponse(user.getId(), user.getUsername(), user.getEmail());
    log.info("User created with id = {}", user.getId());
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<UserResponse>> listUsers() {
    final List<UserResponse> users =
        this.userService.listUsers().stream()
            .map(user -> new UserResponse(user.getId(), user.getUsername(), user.getEmail()))
            .collect(Collectors.toList());
    log.info("Users fetched, count= {}", users.size());
    return new ResponseEntity<>(users, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<UserResponse> getUserById(@PathVariable final Long id) {
    final User user = this.userService.getUserById(id);
    final UserResponse response =
        new UserResponse(user.getId(), user.getUsername(), user.getEmail());
    log.info("User with id = {}", user.getId());
    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<UserResponse> updateUser(
      @PathVariable final Long id, @RequestBody final UserRequest request) {
    final User user = new User();
    user.setUsername(request.username());
    user.setEmail(request.email());
    final User userUpdate = this.userService.updateUser(id, user);
    final UserResponse response =
        new UserResponse(userUpdate.getId(), userUpdate.getUsername(), userUpdate.getEmail());
    log.info("User updated with id = {}", user.getId());
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable final Long id) {
    this.userService.deleteUser(id);
    log.info("User deleted with id = {}", id);
    return ResponseEntity.noContent().build();
  }
}
