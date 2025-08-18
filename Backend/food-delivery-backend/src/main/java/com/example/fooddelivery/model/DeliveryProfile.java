package com.example.fooddelivery.model;

import jakarta.persistence.*;

@Entity
@Table(name = "delivery_profiles")
public class DeliveryProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String vehicleType;
    private String licenseNumber;
    private String phoneNumber;
    private boolean available;
	public DeliveryProfile() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DeliveryProfile(Long id, User user, String vehicleType, String licenseNumber, String phoneNumber,
			boolean available) {
		super();
		this.id = id;
		this.user = user;
		this.vehicleType = vehicleType;
		this.licenseNumber = licenseNumber;
		this.phoneNumber = phoneNumber;
		this.available = available;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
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
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	@Override
	public String toString() {
		return "DeliveryProfile [id=" + id + ", user=" + user + ", vehicleType=" + vehicleType + ", licenseNumber="
				+ licenseNumber + ", phoneNumber=" + phoneNumber + ", available=" + available + "]";
	}
    
    // Getters and setters
}