package com.example.jwt.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.jwt.entity.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer>
{
 Optional<User>findByEmail(String email);
}