package jpa.operation.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jpa.operation.entity.User;
import jpa.operation.service.UserService;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/bulk")
    public List<User> createUsers(@RequestBody List<User> users) {
        return userService.saveUsers(users);
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/paged")
    public Page<User> getUsersPaged(
            @RequestParam int page,
            @RequestParam int size) {
        return userService.getUsersPaged(page, size);
    }

    @GetMapping("/sorted")
    public List<User> getUsersSorted() {
        return userService.getUsersSortedByName();
    }

    @GetMapping("/search/{uname}")
    public List<User> searchUsersByName(@PathVariable String uname) {
        return userService.searchByName(uname);
    }
}
