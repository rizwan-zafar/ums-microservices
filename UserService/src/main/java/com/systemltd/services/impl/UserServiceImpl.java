package com.systemltd.services.impl;

import com.systemltd.dto.user.UserDto;
import com.systemltd.entities.User;
import com.systemltd.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.systemltd.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users= userRepository.findAll();
        return users.stream()
                .map(user -> new UserDto(
                        user.getId(),
                        user.getSubjectId(),
                        user.getName(),
                        user.getRole().name(),
                        user.getEmail(),
                        user.getEmployeeCode(),
                        user.getDepartment(),
                        user.getDesignation(),
                        user.getStatus()
                ))
                .toList();
    }

    @Override
    public UserDto getUserById(Long id) {
            User user = userRepository.findById(id).orElse(null);
            return new UserDto(
                    user.getId(),
                    user.getSubjectId(),
                    user.getName(),
                    user.getRole().name(),
                    user.getEmail(),
                    user.getEmployeeCode(),
                    user.getDesignation(),
                    user.getDepartment(),
                    user.getStatus()
            );
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public UserDto updateUser(Long id, User user) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(user.getName());
            existing.setEmail(user.getDesignation());
            existing.setStatus(user.getDepartment());
            existing.setStatus(user.getStatus());
        }
        User updatedUser=userRepository.save(existing);

        return new UserDto(
                updatedUser.getId(),
                updatedUser.getSubjectId(),
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.getRole().name(),
                updatedUser.getEmployeeCode(),
                updatedUser.getDesignation(),
                updatedUser.getDepartment(),
                updatedUser.getStatus()
        );
    }

    @Override
    public List<UserDto> findUserOfSubject(Long subjectId){
        List<User> users=userRepository.findBySubjectId(subjectId);
        return users.stream()
                .map(user -> new UserDto(
                        user.getId(),
                        user.getSubjectId(),
                        user.getName(),
                        user.getRole().name(),
                        user.getEmail(),
                        user.getEmployeeCode(),
                        user.getDesignation(),
                        user.getDepartment(),
                        user.getStatus()
                ))
                .collect(Collectors.toList());
    }


    public List<User> findUsersByRole(String role){
      return   userRepository.fingRoleBasedUser(role);
    }

    public List<User> findUsersByEmailDomain(String domain)
    {
       return userRepository.findUsersByEmailDomain(domain);
    }

}
