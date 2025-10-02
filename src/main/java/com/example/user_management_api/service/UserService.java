package com.example.user_management_api.service;

import com.example.user_management_api.exception.UserNotFoundException;
import com.example.user_management_api.model.User;
import com.example.user_management_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() { return userRepository.findAll(); }

    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with the provided id: " + id));
    }

    public User createUser(User user){ return userRepository.save(user); }

    public User updateUser(Long id, User updatedUserBody){
        User userToBeUpdated = getUserById(id);
        userToBeUpdated.setId(updatedUserBody.getId());
        userToBeUpdated.setUsername(updatedUserBody.getUsername());
        userToBeUpdated.setPassword(updatedUserBody.getPassword());

        return userRepository.save(userToBeUpdated);
    }

    public void deleteUser(Long id){ userRepository.deleteById(id); }

}
