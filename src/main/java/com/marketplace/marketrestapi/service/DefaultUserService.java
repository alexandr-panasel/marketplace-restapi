package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.entity.Role;
import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.exception.UserNotFoundException;
import com.marketplace.marketrestapi.repository.RoleRepository;
import com.marketplace.marketrestapi.repository.UserRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultUserService implements UserService {

  private final UserRepository userRepository;
 /* private final RoleRepository roleRepository;*/

  @Override
  public void createUser(final User user) {
   /* Role role = roleRepository.findByName(Role.RoleType.ROLE_USER).orElseThrow();
    user.addRole(role);*/
    this.userRepository.save(user);
  }

  @Override
  public List<User> listUsers() {
    return this.userRepository.findAll();
  }

  @Override
  public User getUserById(final Long id) {
    return this.userRepository
        .findById(id)
        .orElseThrow(() -> new UserNotFoundException("User %s not found".formatted(id)));
  }

  @Override
  public User updateUser(final Long id, final User userDetails) {
    return this.userRepository
        .findById(id)
        .map(
            user -> {
              user.setUsername(userDetails.getUsername());
              user.setEmail(userDetails.getEmail());
              return this.userRepository.save(user);
            })
        .orElseThrow(() -> new UserNotFoundException("User %s not found".formatted(id)));
  }

  @Override
  public void deleteUser(final Long id) {
    if (this.userRepository.existsById(id)) {
      this.userRepository.deleteById(id);
    }else {
    throw new UserNotFoundException("User %s is not exist".formatted(id));
    }
  }
}
