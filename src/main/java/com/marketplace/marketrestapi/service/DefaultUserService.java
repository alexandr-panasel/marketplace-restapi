package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.entity.User;
import com.marketplace.marketrestapi.exception.UserNotFoundException;
import com.marketplace.marketrestapi.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultUserService implements UserService {

  private final UserRepository userRepository;

  @Override
  public void createUser(final User user) {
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
    }
    throw new UserNotFoundException("User %s is not exist".formatted(id));
  }
}
