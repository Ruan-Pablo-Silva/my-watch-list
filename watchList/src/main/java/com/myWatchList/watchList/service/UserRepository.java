package com.myWatchList.watchList.service;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myWatchList.watchList.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    
}
