package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Theater;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TheaterRepository extends MongoRepository<Theater, String> {
    
    @Query("{'name': {$regex: ?0, $options: 'i'}, 'isActive': true}")
    List<Theater> findByNameContainingIgnoreCase(String name);
    
    @Query("{'city': ?0, 'isActive': true}")
    List<Theater> findByCity(String city);
    
    @Query("{'state': ?0, 'isActive': true}")
    List<Theater> findByState(String state);
    
    @Query("{'pincode': ?0, 'isActive': true}")
    List<Theater> findByPincode(String pincode);
    
    @Query("{'city': ?0, 'state': ?1, 'isActive': true}")
    List<Theater> findByCityAndState(String city, String state);
    
    @Query("{'amenities': {$in: ?0}, 'isActive': true}")
    List<Theater> findByAmenitiesIn(List<String> amenities);
    
    @Query("{'isActive': true}")
    List<Theater> findAllActiveTheaters();
    
    @Query("{'$or': [{'name': {$regex: ?0, $options: 'i'}}, {'address': {$regex: ?0, $options: 'i'}}], 'isActive': true}")
    List<Theater> searchTheaters(String searchTerm);
}
