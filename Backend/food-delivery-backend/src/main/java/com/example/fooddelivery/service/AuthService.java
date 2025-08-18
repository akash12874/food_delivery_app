
//
//import java.io.IOException;
//
//import org.springframework.security.core.Authentication;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.example.fooddelivery.config.JwtUtil;
//import com.example.fooddelivery.dto.AuthResponse;
//import com.example.fooddelivery.dto.LoginRequest;
//import com.example.fooddelivery.dto.RegisterRequest;
//import com.example.fooddelivery.exception.EmailAlreadyExistsException;
//import com.example.fooddelivery.exception.UserNotFoundException;
//import com.example.fooddelivery.model.*;
//import com.example.fooddelivery.repository.*;
//
//@Service
//public class AuthService {
//
//    private final UserRepository userRepository;
//    private final RestaurantProfileRepository restaurantRepo;
//    private final DeliveryProfileRepository deliveryRepo;
//    private final CustomerProfileRepository customerRepo;
//    private final PasswordEncoder passwordEncoder;
//    private final JwtUtil jwtUtil;
//    private final FileStorageService fileStorageService;
//
//    public AuthService(
//            UserRepository userRepository,
//            RestaurantProfileRepository restaurantRepo,
//            DeliveryProfileRepository deliveryRepo,
//            CustomerProfileRepository customerRepo,
//            PasswordEncoder passwordEncoder,
//            JwtUtil jwtUtil, FileStorageService fileStorageService) {
//        this.userRepository = userRepository;
//        this.restaurantRepo = restaurantRepo;
//        this.deliveryRepo = deliveryRepo;
//        this.customerRepo = customerRepo;
//        this.passwordEncoder = passwordEncoder;
//        this.jwtUtil = jwtUtil;
//		this.fileStorageService = fileStorageService;
//    }
//
//    /**
//     * Register for CUSTOMER, DELIVERY, ADMIN
//     * (RESTAURANT with files is handled by registerRestaurantWithImages)
//     */
//    public AuthResponse register(RegisterRequest request) {
//        if (userRepository.existsByEmail(request.getEmail())) {
//            throw new EmailAlreadyExistsException("Email already exists");
//        }
//
//        User user = new User();
//        user.setName(request.getName());
//        user.setEmail(request.getEmail());
//        user.setPassword(passwordEncoder.encode(request.getPassword())); // BCrypt
//        user.setRole(request.getRole());
//
//        // String-based verification status
//        String isVerified = (request.getRole() == Role.CUSTOMER || request.getRole() == Role.ADMIN)
//                ? "APPROVED"
//                : "PENDING";
//        user.setVerificationStatus(isVerified);
//
//        userRepository.save(user);
//
//        switch (user.getRole()) {
//            case DELIVERY -> {
//                DeliveryProfile dp = new DeliveryProfile();
//                dp.setUser(user);
//                dp.setVehicleType(request.getVehicleType());
//                dp.setLicenseNumber(request.getLicenseNumber());
//                dp.setPhoneNumber(request.getPhoneNumber());
//                dp.setAvailable(false);
//                deliveryRepo.save(dp);
//            }
//            case CUSTOMER -> {
//                CustomerProfile cp = new CustomerProfile();
//                cp.setUser(user);
//                cp.setAddress(request.getAddress());
//                cp.setPhoneNumber(request.getPhoneNumber());
//                customerRepo.save(cp);
//            }
//            case ADMIN -> {
//                // nothing extra
//            }
//            case RESTAURANT -> {
//                // Not supported here. Use registerRestaurantWithImages.
//                throw new IllegalArgumentException("Use /register/restaurant multipart endpoint for restaurant registration.");
//            }
//        }
//
//        String token = jwtUtil.generateToken(user.getEmail());
//        return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole());
//    }
//
//    /**
//     * Register RESTAURANT with image uploads
//     */
// // NEW: restaurant with image path saving
//    public AuthResponse registerRestaurantWithImages(RegisterRequest request,
//                                                     MultipartFile logoImage,
//                                                     MultipartFile menuImage) {
//        if (userRepository.existsByEmail(request.getEmail())) {
//            throw new EmailAlreadyExistsException("Email already exists");
//        }
//
//        User user = new User();
//        user.setName(request.getName());
//        user.setEmail(request.getEmail());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//        user.setRole(Role.RESTAURANT);
//        user.setVerificationStatus("PENDING");
//        userRepository.save(user);
//
//        RestaurantProfile rp = new RestaurantProfile();
//        rp.setUser(user);
//        rp.setRestaurantName(request.getRestaurantName());
//        rp.setLocation(request.getLocation());
//        rp.setContactNumber(request.getContactNumber());
//        rp.setOpeningHours(request.getOpeningHours());
//
//        // save files -> get file names
//        String logoFileName = fileStorageService.save(logoImage);
//        String menuFileName = fileStorageService.save(menuImage);
//        rp.setLogoPath(logoFileName);
//        rp.setMenuImagePath(menuFileName);
//
//        restaurantRepo.save(rp);
//
//        String token = jwtUtil.generateToken(user.getEmail());
//        return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole());
//    }
//
//    public AuthResponse login(LoginRequest request) {
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new UserNotFoundException("User not found"));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid email or password");
//        }
//
//        if ((user.getRole() == Role.RESTAURANT || user.getRole() == Role.DELIVERY)
//                && !"APPROVED".equalsIgnoreCase(user.getIsVerified())) {
//            throw new RuntimeException("Your account is not approved by admin. Please wait.");
//        }
//
//        String token = jwtUtil.generateToken(user.getEmail());
//        return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole());
//    }
//
//    public AuthResponse getProfile(Authentication auth) {
//        String email = auth.getName();
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new UserNotFoundException("User not found"));
//        return new AuthResponse(null, user.getName(), user.getEmail(), user.getRole());
//    }
//}

package com.example.fooddelivery.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.fooddelivery.config.JwtUtil;
import com.example.fooddelivery.dto.AuthResponse;
import com.example.fooddelivery.dto.LoginRequest;
import com.example.fooddelivery.dto.RegisterRequest;
import com.example.fooddelivery.exception.EmailAlreadyExistsException;
import com.example.fooddelivery.exception.UserNotFoundException;
import com.example.fooddelivery.model.*;
import com.example.fooddelivery.repository.*;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RestaurantProfileRepository restaurantRepo;
    private final DeliveryProfileRepository deliveryRepo;
    private final CustomerProfileRepository customerRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final FileStorageService fileStorageService;

    public AuthService(UserRepository userRepository,
                       RestaurantProfileRepository restaurantRepo,
                       DeliveryProfileRepository deliveryRepo,
                       CustomerProfileRepository customerRepo,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       FileStorageService fileStorageService) {
        this.userRepository = userRepository;
        this.restaurantRepo = restaurantRepo;
        this.deliveryRepo = deliveryRepo;
        this.customerRepo = customerRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.fileStorageService = fileStorageService;
    }

    /**
     * CUSTOMER, DELIVERY, ADMIN register here.
     * RESTAURANT must call registerRestaurantWithImages (multipart).
     */
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        String verification = (request.getRole() == Role.CUSTOMER || request.getRole() == Role.ADMIN)
                ? "APPROVED" : "PENDING";
        user.setVerificationStatus(verification);

        userRepository.save(user);

        switch (user.getRole()) {
            case DELIVERY:
                DeliveryProfile dp = new DeliveryProfile();
                dp.setUser(user);
                dp.setVehicleType(request.getVehicleType());
                dp.setLicenseNumber(request.getLicenseNumber());
                dp.setPhoneNumber(request.getPhoneNumber());
                dp.setAvailable(false);
                deliveryRepo.save(dp);
                break;

            case CUSTOMER:
                CustomerProfile cp = new CustomerProfile();
                cp.setUser(user);
                cp.setAddress(request.getAddress());
                cp.setPhoneNumber(request.getPhoneNumber());
                customerRepo.save(cp);
                break;

            case ADMIN:
                // no extra profile
                break;

            case RESTAURANT:
                throw new IllegalArgumentException("Use /register/restaurant (multipart) for restaurants.");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole(),
                "Registered successfully");
    }

    /**
     * RESTAURANT registration (multipart -> stores image PATHS)
     */
    public AuthResponse registerRestaurantWithImages(RegisterRequest request,
            MultipartFile logoImage,
            MultipartFile menuImage) {
if (userRepository.existsByEmail(request.getEmail())) {
throw new EmailAlreadyExistsException("Email already exists");
}

User user = new User();
user.setName(request.getName());
user.setEmail(request.getEmail());
user.setPassword(passwordEncoder.encode(request.getPassword()));
user.setRole(Role.RESTAURANT);
user.setVerificationStatus("PENDING");
userRepository.save(user);

RestaurantProfile rp = new RestaurantProfile();
rp.setUser(user);
rp.setRestaurantName(request.getRestaurantName());
rp.setLocation(request.getLocation());
rp.setContactNumber(request.getContactNumber());
rp.setOpeningHours(request.getOpeningHours());

String logoPath = fileStorageService.save(logoImage);
String menuPath = fileStorageService.save(menuImage);
rp.setLogoPath(logoPath);
rp.setMenuImagePath(menuPath);

restaurantRepo.save(rp);

String token = jwtUtil.generateToken(user.getEmail());
return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole(),
"Restaurant registered. Await admin approval.");
}


    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        if ((user.getRole() == Role.RESTAURANT || user.getRole() == Role.DELIVERY)
                && !"APPROVED".equalsIgnoreCase(user.getIsVerified())) {
            throw new RuntimeException("Your account is not approved by admin. Please wait.");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getName(), user.getEmail(), user.getRole(),
                "Login successful");
    }

    public AuthResponse getProfile(Authentication auth) {
        String email = auth.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return new AuthResponse(null, user.getName(), user.getEmail(), user.getRole(), null);
    }
}

