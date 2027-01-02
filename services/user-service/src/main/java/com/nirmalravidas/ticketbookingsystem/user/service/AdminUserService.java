package com.nirmalravidas.ticketbookingsystem.user.service;

import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.error.UserErrorCode;
import com.nirmalravidas.ticketbookingsystem.user.exception.UserNotFoundException;
import com.nirmalravidas.ticketbookingsystem.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AdminUserService {
    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Retrieve users using pagination to avoid loading all records at once
    @Transactional(readOnly = true)
    public Page<User> getAllUsers(Pageable pageable){
        return userRepository.findAll(pageable);
    }

    // Fetches a user by their unique ID
    @Transactional(readOnly = true)
    public User getUserById(UUID userId){
        return userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException(UserErrorCode.USER_NOT_FOUND)
        );
    }

    // update the enabled status of an existing user
    @Transactional
    public User updateUserStatus(UUID userId, boolean enabled){
        User user = userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException(UserErrorCode.USER_NOT_FOUND)
        );

        user.setEnabled(enabled);

        return userRepository.save(user);
    }
}
