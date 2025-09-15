package com.booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booking.Model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
