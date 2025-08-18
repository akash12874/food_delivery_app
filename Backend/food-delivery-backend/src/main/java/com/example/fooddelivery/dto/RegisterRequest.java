package com.example.fooddelivery.dto;

import com.example.fooddelivery.model.Role;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;

    // Restaurant
    private String restaurantName;
    private String location;
//    private String logoUrl;
//    private String menuImageUrl;
    private String contactNumber;
    private String openingHours;

    // Delivery
    private String vehicleType;
    private String licenseNumber;
    private String phoneNumber;

    // Customer
    private String address;

    // is_verified status message instead of boolean
    private String verificationStatus; // Ex: "Pending", "Approved", "Rejected"

    public RegisterRequest() {
        super();
    }

    public RegisterRequest(String name, String email, String password, Role role, String restaurantName,
                           String location, String logoUrl, String menuImageUrl, String contactNumber, String openingHours,
                           String vehicleType, String licenseNumber, String phoneNumber, String address,
                           String verificationStatus) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.restaurantName = restaurantName;
        this.location = location;
//        this.logoUrl = logoUrl;
//        this.menuImageUrl = menuImageUrl;
        this.contactNumber = contactNumber;
        this.openingHours = openingHours;
        this.vehicleType = vehicleType;
        this.licenseNumber = licenseNumber;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.verificationStatus = verificationStatus;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

//    public String getLogoUrl() {
//        return logoUrl;
//    }
//
//    public void setLogoUrl(String logoUrl) {
//        this.logoUrl = logoUrl;
//    }
//
//    public String getMenuImageUrl() {
//        return menuImageUrl;
//    }
//
//    public void setMenuImageUrl(String menuImageUrl) {
//        this.menuImageUrl = menuImageUrl;
//    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    @Override
    public String toString() {
        return "RegisterRequest [name=" + name + ", email=" + email + ", password=" + password + ", role=" + role
                + ", restaurantName=" + restaurantName + ", location=" + location + ", contactNumber=" + contactNumber + ", openingHours="
                + openingHours + ", vehicleType=" + vehicleType + ", licenseNumber=" + licenseNumber + ", phoneNumber="
                + phoneNumber + ", address=" + address + ", verificationStatus=" + verificationStatus + "]";
    }
}
