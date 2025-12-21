package com.moove.sandbox.demo.service;

import com.moove.sandbox.demo.entity.User;
import com.moove.sandbox.demo.model.UserDto;
import com.moove.sandbox.demo.repo.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        List<User> users =  userRepository.findAll();

        return users.stream().map(user -> new UserDto(
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber()
        )).toList();

    }

    @Transactional
    public void addUser(UserDto userDto) {

        User user = new User();
        user.setName(userDto.name());
        user.setEmail(userDto.email());
        user.setPhoneNumber(userDto.phoneNumber());

        userRepository.save(user);
    }

}
