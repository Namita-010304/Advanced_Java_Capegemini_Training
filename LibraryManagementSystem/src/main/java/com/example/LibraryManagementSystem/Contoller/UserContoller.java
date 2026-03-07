package com.example.LibraryManagementSystem.Contoller;

import com.example.LibraryManagementSystem.Model.User;
import com.example.LibraryManagementSystem.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserContoller {
    private final UserService userService;
    public UserContoller(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    @PostMapping("/register")
    public  String register(@Valid @ModelAttribute("user")User user , BindingResult result)
    {
        if(result.hasErrors()){
            return "register";
        }
        userService.registerUser(user);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    @PostMapping("/login")
    public String login(@ModelAttribute("user") User user,
                        Model model) {

        boolean valid = userService.login(
                user.getEmail(),
                user.getPassword()
        );

        if (valid) {
            return "redirect:/dashboard";
        }

        model.addAttribute("error", "Invalid credentials");
        return "login";
    }
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}

