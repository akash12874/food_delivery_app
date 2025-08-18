//package com.example.fooddelivery.repository;
//
//import com.example.fooddelivery.model.Order;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.time.LocalDateTime;
//
//public interface OrderRepository extends JpaRepository<Order, Long> {
//
//    // Total revenue from all orders
//    @Query("SELECT SUM(o.totalPrice) FROM Order o")
//    double sumRevenue();
//
//    // Count distinct customers who ordered in the last 30 days
//    @Query("SELECT COUNT(DISTINCT o.user.email) FROM Order o WHERE o.createdAt >= :cutoff")
//    long countDistinctCustomerEmailsInLastMonth(LocalDateTime cutoff);
//}


package com.example.fooddelivery.repository;

import com.example.fooddelivery.model.Order;
import com.example.fooddelivery.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // ✅ Total revenue from all orders
    @Query("SELECT SUM(o.totalPrice) FROM Order o")
    Double sumRevenue();

    // ✅ Total number of orders
    @Query("SELECT COUNT(o) FROM Order o")
    Long totalOrders();

    // ✅ Count distinct users who placed orders in the last 30 days
    @Query("SELECT DISTINCT o.user FROM Order o WHERE o.createdAt >= :cutoff")
    List<User> findActiveUsersInLast30Days(LocalDateTime cutoff);

    // ✅ Find users with no orders in last 30 days (you'll use this via service method)
    List<Order> findByUserAndCreatedAtAfter(User user, LocalDateTime cutoff);
}
