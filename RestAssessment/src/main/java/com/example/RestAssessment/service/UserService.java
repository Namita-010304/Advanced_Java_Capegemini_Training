package com.example.RestAssessment.service;

import com.example.RestAssessment.dto.LoginRequestDTO;
import com.example.RestAssessment.dto.RegisterRequestDTO;
import com.example.RestAssessment.dto.UserResponseDTO;
import com.example.RestAssessment.entity.User;
import com.example.RestAssessment.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    public UserResponseDTO register(RegisterRequestDTO dto) {

        User user = modelMapper.map(dto, User.class);

        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    public UserResponseDTO login(LoginRequestDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!user.getPassword().equals(dto.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return modelMapper.map(user, UserResponseDTO.class);
    }

    public UserResponseDTO getUserById(Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return modelMapper.map(user, UserResponseDTO.class);
    }
}