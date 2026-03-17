package com.users.repository;

import com.users.entity.Role;
import com.users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
       Optional<User> findByEmail(String email);
       boolean existsByEmail(String email);
       List<User> findByRole(Role role);
       List<User> findAllByOrderByIdAsc();

}
