package com.example.LibraryManagementSystem.Service;

import com.example.LibraryManagementSystem.Model.User;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class UserService {
    List<User>users=new ArrayList<>();
    public void registerUser(User user) {
        users.add(user);
    }
    public boolean login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }


}
