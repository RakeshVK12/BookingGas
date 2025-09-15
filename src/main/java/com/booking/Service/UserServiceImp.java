package com.booking.Service;

import org.springframework.stereotype.Service;

import com.booking.Model.User;
import com.booking.Repository.UserRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService{
	
	private UserRepository userRepo; // constructor Injection
	
	@Override
	public User registerUser(User user) {
		return userRepo.save(user);
	}

	@Override
	public User getById(Long id) {

		return userRepo.getById(id);
	}

}
