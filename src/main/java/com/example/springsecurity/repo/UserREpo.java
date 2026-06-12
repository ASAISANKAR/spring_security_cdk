package com.example.springsecurity.repo;

import com.example.springsecurity.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserREpo extends JpaRepository<Users, Integer> {
  Users findByUsername(String username);
}
