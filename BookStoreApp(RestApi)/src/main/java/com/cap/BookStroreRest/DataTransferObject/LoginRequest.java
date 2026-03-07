package com.cap.BookStroreRest.DataTransferObject;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    private String email ;
    private String  userName;
}
