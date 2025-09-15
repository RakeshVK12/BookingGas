package com.booking.Service;

import com.booking.Model.User;

public interface UserService {
	User registerUser(User user);
	User getById(Long id);
}
