package com.example.service;

/**
 * Service for managing user-related operations.
 */
public class UserService {

    private static final int MAX_USERS = 100;

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Retrieves the total number of registered users.
     *
     * @return the user count
     */
    public int getUserCount() {
        return userRepository.count();
    }
}