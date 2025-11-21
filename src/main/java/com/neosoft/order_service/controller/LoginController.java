package com.neosoft.order_service.controller;

import com.neosoft.order_service.model.LoginRequest;
import com.neosoft.order_service.model.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            //authService.login(request);
            List<String> roles = new ArrayList<>();
            roles.add("ADMIN");
            roles.add("USER");

            List<String> scopes = new ArrayList<>();
            scopes.add("READ");
            scopes.add("WRITE");
            LoginResponse response = new LoginResponse(1L,"deepakdagade3536@gmail.com",roles,scopes);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid credentials"));
        }
    }
}
