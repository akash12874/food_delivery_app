package com.example.fooddelivery.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.fooddelivery.dto.AuthResponse;
import com.example.fooddelivery.dto.LoginRequest;
import com.example.fooddelivery.dto.RegisterRequest;
import com.example.fooddelivery.model.Role;
import com.example.fooddelivery.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ========================= REGISTER =========================
    @PostMapping("/register/customer")
    public ResponseEntity<AuthResponse> registerCustomer(@RequestBody RegisterRequest request) {
        request.setRole(Role.CUSTOMER);
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/register/delivery")
    public ResponseEntity<AuthResponse> registerDelivery(@RequestBody RegisterRequest request) {
        request.setRole(Role.DELIVERY);
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Restaurant registration WITH image upload (multipart/form-data)
     * Frontend must send:
     *  - request: JSON (RegisterRequest) as @RequestPart("request")
     *  - logoImage: MultipartFile (optional)
     *  - menuImage: MultipartFile (optional)
     */
    @PostMapping(value = "/register/restaurant", consumes = {"multipart/form-data"})
    public ResponseEntity<AuthResponse> registerRestaurant(
            @RequestPart("request") RegisterRequest request,
            @RequestPart(value = "logoImage", required = false) MultipartFile logoImage,
            @RequestPart(value = "menuImage", required = false) MultipartFile menuImage) {
        request.setRole(Role.RESTAURANT);
        AuthResponse response = authService.registerRestaurantWithImages(request, logoImage, menuImage);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @PostMapping("/register/admin")
    public ResponseEntity<AuthResponse> registerAdmin(@RequestBody RegisterRequest request) {
        request.setRole(Role.ADMIN);
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ========================= LOGIN =========================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }

    // ========================= GET PROFILE =========================
    @GetMapping("/me")
    public ResponseEntity<AuthResponse> getProfile(Authentication authentication) {
        AuthResponse response = authService.getProfile(authentication);
        return ResponseEntity.ok(response);
    }
}
