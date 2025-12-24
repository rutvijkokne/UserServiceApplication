package com.market.user.service;

import com.market.user.dto.UserRequest;
import com.market.user.dto.UserResponse;
import com.market.user.exception.UserNotFoundException;
import com.market.user.model.User;
import com.market.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setFullName(request.fullName());
        user.setPhone(request.phone());
        User savedUser = repository.save(user);
        return mapToResponse(savedUser);

    }

    public UserResponse getUser(Long id) {
        User user=repository.findById(id).orElseThrow(()-> new UserNotFoundException(id));
        return mapToResponse(user);
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        User user=repository.findById(id).orElseThrow(()-> new UserNotFoundException(id));
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setFullName(request.fullName());
        user.setPhone(request.phone());
        User updatedUser=repository.save(user);
        return mapToResponse(updatedUser);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),user.getEmail(),user.getFullName(),user.getPhone()
        );
    }
}
