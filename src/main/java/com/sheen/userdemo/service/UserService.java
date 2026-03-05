package com.sheen.userdemo.service;

import com.sheen.userdemo.dto.UserDto;
import com.sheen.userdemo.model.User;
import com.sheen.userdemo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User create(String username, String email) {
        User user = new User();

        user.setUsername(username);
        user.setEmail(email);

        return userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!");
        }
        userRepository.deleteById(id);
    }

    public User update(Long id, UserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found!"));

        if (dto.username() != null) {
            user.setUsername(dto.username());
        }

        if (dto.email() != null) {
            user.setEmail(dto.email());
        }

        return userRepository.save(user);
    }
}
