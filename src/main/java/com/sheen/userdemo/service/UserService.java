package com.sheen.userdemo.service;

import com.sheen.userdemo.exception.UserAlreadyExistException;
import com.sheen.userdemo.exception.UserNotFoundException;
import com.sheen.userdemo.model.User;
import com.sheen.userdemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User create(String email, String password) {
        // check if user exist
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistException(email);
        }
        User user = User.create(email, password);

        user.setPassword(password);
        user.setEmail(email);

        userRepository.save(user);
        return user;
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
        userRepository.deleteById(id);
    }

    public User findByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException());

        return user;
    }

    public boolean existByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
