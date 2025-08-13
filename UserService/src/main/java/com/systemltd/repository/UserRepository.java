package com.systemltd.repository;

import com.systemltd.dto.user.UserDto;
import com.systemltd.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String username);
    List<User> findBySubjectId(Long subjectId);
}
