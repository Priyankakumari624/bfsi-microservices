package com.example.bfsi.auth_service.controller;

import com.example.bfsi.auth_service.dto.LoginRequest;
import com.example.bfsi.auth_service.dto.customerDTO;
import com.example.bfsi.auth_service.model.User;
import com.example.bfsi.auth_service.service.AuthService;
import com.example.bfsi.auth_service.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;


    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User savedUser = authService.register(user); // save to DB
            return ResponseEntity.ok(savedUser); // return saved user as JSON
        } catch (Exception e) {
            e.printStackTrace(); // log it
            return ResponseEntity.status(500).body("{\"error\":\"Registration failed\"}");
        }
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        System.out.println("\n----- LOGIN START -----");
        System.out.println("Input username: " + loginRequest.getUsername());
        System.out.println("Input password: " + loginRequest.getPassword());

        try {
            User user = authService.getUserByUsername(loginRequest.getUsername());
            System.out.println("Fetched user = " + user);

            if (user == null) {
                System.out.println("User NOT found in DB");
                return ResponseEntity.status(401).body("Invalid username or password");
            }

            System.out.println("DB Password = " + user.getPassword());
            System.out.println("Matching password...");

            boolean match = passwordEncoder.matches(
                    loginRequest.getPassword(),
                    user.getPassword()
            );

            System.out.println("Password match result = " + match);

            if (!match) {
                System.out.println("Password does NOT match");
                return ResponseEntity.status(401).body("Invalid username or password");
            }

            String token = jwtUtil.generateToken(user.getUsername());
            System.out.println("Generated token: " + token);

            System.out.println("----- LOGIN END SUCCESS -----\n");
            return ResponseEntity.ok(token);

        } catch (Exception ex) {
            System.out.println("----- LOGIN ERROR -----");
            ex.printStackTrace(); // ← forces red error
            System.out.println("----- END ERROR -----");
            return ResponseEntity.status(500).body("Internal Server Error");
        }
    }
    @GetMapping("/profile/{username}")
    public ResponseEntity<?> getProfile(@PathVariable String username) {
        try {
            // 1️⃣ Get the user from auth-service
            User user = authService.getUserByUsername(username);
            if (user == null) {
                return ResponseEntity.status(404).body("User not found");
            }

            // 2️⃣ Call customer-service to get the customer by userId
            String url = "http://localhost:8082/customer/by-user-id/" + user.getId();
            ResponseEntity<customerDTO> response = restTemplate.getForEntity(url, customerDTO.class);
            customerDTO customer = response.getBody();

            // 3️⃣ Check if customer exists
            if (customer == null) {
                return ResponseEntity.status(404).body("Customer not found");
            }

            // 4️⃣ Return customer
            return ResponseEntity.ok(customer);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error fetching profile");
        }
    }






}
