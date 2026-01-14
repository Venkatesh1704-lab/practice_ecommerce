package com.ecommerce.aritha.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;

@Data
@RequiredArgsConstructor
public class AuthRequest {
    private String username;
    private String password;


}
