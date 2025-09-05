package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    
    Optional<User> findByEmail(String email);
    
    Optional<User> findByPhoneNumber(String phoneNumber);
    
    @Query("{'email': ?0, 'isActive': true}")
    Optional<User> findActiveUserByEmail(String email);
    
    @Query("{'city': ?0, 'isActive': true}")
    List<User> findActiveUsersByCity(String city);
    
    @Query("{'isActive': true}")
    List<User> findAllActiveUsers();
    
    boolean existsByEmail(String email);
    
    boolean existsByPhoneNumber(String phoneNumber);
}
