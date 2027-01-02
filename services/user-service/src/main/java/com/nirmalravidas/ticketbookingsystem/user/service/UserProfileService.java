package com.nirmalravidas.ticketbookingsystem.user.service;

import com.nirmalravidas.ticketbookingsystem.user.dto.UpdateProfileRequest;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.error.UserErrorCode;
import com.nirmalravidas.ticketbookingsystem.user.exception.UserNotFoundException;
import com.nirmalravidas.ticketbookingsystem.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserProfileService {
    private final UserRepository userRepository;

    public UserProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // retrieve the currently authenticated user by their UUID
    @Transactional(readOnly = true)
    public User getCurrentUser(UUID userId){
        return userRepository.findById(userId).orElseThrow(()->
                new UserNotFoundException(UserErrorCode.USER_NOT_FOUND)
        );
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
