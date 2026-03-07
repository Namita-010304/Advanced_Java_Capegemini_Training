package com.example.demo.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public String handleGlobalException(Exception ex , Model model){
        model.addAttribute("errorMeassge","Something went wrong!" +ex.getMessage());
        return "error-page";
    }
}

