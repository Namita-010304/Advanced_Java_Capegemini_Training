package com.example.SpringSecurity.Service;


import com.example.SpringSecurity.Dto.AuthResponse;
import com.example.SpringSecurity.Dto.LoginRequest;
import com.example.SpringSecurity.Dto.RegisterRequest;
import com.example.SpringSecurity.Entity.Role;
import com.example.SpringSecurity.Entity.User;
import com.example.SpringSecurity.Repository.UserRepository;
import com.example.SpringSecurity.Security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final ModelMapper modelMapper;

    public String register(RegisterRequest request){
        User user= modelMapper.map(request,User.class);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));
        userRepository.save(user);
        return "USer registered successfully";
    }


    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByUserName(request.getUserName()).orElseThrow(()-> new RuntimeException("User not found!"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid Credential");
        }
        String token = jwtUtil.generateToken(user.getUserName(), user.getRole().name());
        return new AuthResponse(token, user.getUserName(), user.getRole().name());
    }

}
