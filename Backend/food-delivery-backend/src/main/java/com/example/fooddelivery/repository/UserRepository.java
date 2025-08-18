//package com.example.fooddelivery.repository;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import com.example.fooddelivery.model.User;
//
//public interface UserRepository extends JpaRepository<User, Long>{
//	Optional<User> findByEmail(String email);
//	
//	boolean existsByEmail(String email);
//	
//	List<User> findByIsVerified(String isVerified);
//
//}

package com.example.fooddelivery.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.fooddelivery.model.Role;
import com.example.fooddelivery.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);
    // ✅ CORRECT: Compare string "PENDING" or "APPROVED"
    List<User> findByIsVerified(String isVerified);

    // ✅ Optional: Fetch by role + verification
    List<User> findByRoleAndIsVerified(Role role, String isVerified);
    
    @Query("SELECT u.email FROM User u WHERE u.role = 'CUSTOMER'")
    List<String> findAllCustomerEmails();
    List<User> findByRole(Role role);

}
