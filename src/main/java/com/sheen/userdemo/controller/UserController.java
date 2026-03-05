package com.sheen.userdemo.controller;

import com.sheen.userdemo.dto.UserDto;
import com.sheen.userdemo.model.User;
import com.sheen.userdemo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User create(@RequestBody UserDto dto) {
        return userService.create(dto.username(), dto.email());
    }

    @GetMapping
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok("User Deleted");
    }

    @PatchMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody UserDto dto) {
        return userService.update(id, dto);
    }
}
