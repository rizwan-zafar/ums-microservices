package com.systemltd.services;
import com.systemltd.dto.user.UserDto;
import com.systemltd.entities.User;

import java.util.List;
public interface UserService {

    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    User createUser(User user);
    UserDto updateUser(Long id, User user);
    List<UserDto> findUserOfSubject(Long subjectId);

    List<User> findUsersByRole(String role);
    List<User> findUsersByEmailDomain(String domain);
}