//package com.example.fooddelivery.scheduler;
//
//import java.util.List;
//
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import com.example.fooddelivery.model.User;
//import com.example.fooddelivery.repository.UserRepository;
//import com.example.fooddelivery.service.EmailService;
//import com.example.fooddelivery.service.SMSService;
//
//@Component
//public class InactiveUserNotifier {
//
//    private final UserRepository userRepository;
//    private final EmailService emailService;
//    private final SMSService smsService;
//
//    public InactiveUserNotifier(UserRepository userRepository,
//                                EmailService emailService,
//                                SMSService smsService) {
//        this.userRepository = userRepository;
//        this.emailService = emailService;
//        this.smsService = smsService;
//    }
//
//    @Scheduled(cron = "0 0 9 * * *") // every day at 9 AM
//    public void notifyInactiveUsers() {
//        List<User> users = userRepository.findAll();
//
//        for (User user : users) {
//            // In real logic, check last order timestamp
//            // Here just dummy simulation for now
//            if (user.getRole().name().equals("CUSTOMER") && user.isVerified()) {
//                emailService.sendEmail(user.getEmail(), "We miss you!",
//                        "Hey " + user.getName() + ", come back and check out new dishes!");
//
//                smsService.sendSMS(user.getEmail(), "Don't miss out! Your favorite restaurants await.");
//            }
//        }
//    }
//}
package com.example.fooddelivery.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.fooddelivery.model.Role;
import com.example.fooddelivery.model.User;
import com.example.fooddelivery.repository.OrderRepository;
import com.example.fooddelivery.repository.UserRepository;
import com.example.fooddelivery.service.EmailService;
import com.example.fooddelivery.service.SMSService;

@Component
public class InactiveUserNotifier {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final EmailService emailService;
    private final SMSService smsService;

    public InactiveUserNotifier(UserRepository userRepository,
                                OrderRepository orderRepository,
                                EmailService emailService,
                                SMSService smsService) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.emailService = emailService;
        this.smsService = smsService;
    }

    @Scheduled(cron = "0 0 9 * * *") // daily at 9 AM
    public void notifyInactiveUsers() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(30);

        // ✅ FIXED: declare allUsers properly
        List<User> allUsers = userRepository.findByRole(Role.CUSTOMER);

        List<User> activeUsers = orderRepository.findActiveUsersInLast30Days(cutoff);

        for (User user : allUsers) {
            if ("APPROVED".equalsIgnoreCase(user.getIsVerified()) && !activeUsers.contains(user)) {
                emailService.sendEmail(
                        user.getEmail(),
                        "We miss you!",
                        "Hey " + user.getName() + ", come back and check out new dishes!"
                );

                smsService.sendSMS(
                        user.getEmail(),
                        "Don't miss out! Your favorite restaurants await."
                );
            }
        }
    }
}
