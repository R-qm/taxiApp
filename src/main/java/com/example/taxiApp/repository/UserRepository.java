package com.example.taxiApp.repository;

import com.example.taxiApp.models.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Users findUserByEmail(String email);

//    @Query("SELECT u FROM Users u WHERE u.email = :email")
//    Users findUserByUsername(@Param("email")Object unknownAttr1);

}