package com.parking.smart_parking.repository;

import com.parking.smart_parking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}