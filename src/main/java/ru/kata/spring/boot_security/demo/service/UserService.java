package ru.kata.spring.boot_security.demo.service;


import org.springframework.security.core.userdetails.UserDetailsService;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;

import java.util.List;
import java.util.Set;

public interface UserService extends UserDetailsService {
    List<User> getAllUsers();

    User getUser(Long id);

    User findByUsername(String username);

    void saveUser(User user);

    void deleteUser(Long id);

    void updateUser(User user, String[] roleNames);

    void saveUserWithRoles(User user, String[] roleNames);

    Set<Role> mapRoleNames(String[] roleNames);
}
