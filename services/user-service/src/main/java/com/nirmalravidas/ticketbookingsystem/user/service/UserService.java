package com.nirmalravidas.ticketbookingsystem.user.service;

import com.nirmalravidas.ticketbookingsystem.user.dto.RegisterRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.UpdateProfileRequest;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.error.UserErrorCode;
import com.nirmalravidas.ticketbookingsystem.user.exception.EmailAlreadyExistsException;
import com.nirmalravidas.ticketbookingsystem.user.exception.UserNotFoundException;
import com.nirmalravidas.ticketbookingsystem.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerUser(RegisterRequest request){
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if(userRepository.existsByEmail(email)){
            throw new EmailAlreadyExistsException(UserErrorCode.EMAIL_ALREADY_EXISTS);
        }

        User user = User.create(
                request.firstName().trim(),
                request.lastName().trim(),
                email,
                passwordEncoder.encode(request.password()),
                request.phoneNumber()
        );

        return userRepository.save(user);
    }

    // retrieve the currently authenticated user by their UUID
    @Transactional(readOnly = true)
    public User getCurrentUser(UUID userId){
        return userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException(UserErrorCode.USER_NOT_FOUND)
        );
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

    // Update the profile of the currently authenticated user.
    @Transactional
    public User updateProfile(UUID userId, UpdateProfileRequest request){

        // Fetch the authenticated user's account.
        User user = userRepository.findById(userId).orElseThrow(() ->
                new UserNotFoundException(UserErrorCode.USER_NOT_FOUND)
        );

        // Update only the permitted profile fields.
        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());
        user.setPhoneNumber(request.phoneNumber().trim());

        return  userRepository.save(user);
    }
}












