package com.systemltd.repository;

import com.systemltd.dto.user.UserDto;
import com.systemltd.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String username);
    List<User> findBySubjectId(Long subjectId);

    @Query(
            value= "SELECT * FROM users u WHERE u.role=:role",
            nativeQuery=true
    )
    List<User> fingRoleBasedUser(@Param("role") String role);

    @Query(
            value = "SELECT * FROM users u WHERE u.email LIKE CONCAT('%', :domain)",
            nativeQuery = true
    )
    List<User> findUsersByEmailDomain(@Param("domain") String domain);

}

