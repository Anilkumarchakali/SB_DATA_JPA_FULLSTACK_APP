package jpa.operation.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jpa.operation.entity.User;
import jpa.operation.repo.UserRepository;
@Service
public class UserService {

	private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> saveUsers(List<User> users) {
        return userRepository.saveAll(users);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Page<User> getUsersPaged(int page, int size) {
        return userRepository.findAll(PageRequest.of(page, size));
    }

    public List<User> getUsersSortedByName() {
        return userRepository.findAll(Sort.by("uname"));
    }

    public List<User> searchByName(String uname) {
        return userRepository.findByUname(uname);
    }
}
