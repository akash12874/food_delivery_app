package com.example.fooddelivery.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_profiles")
public class RestaurantProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String restaurantName;
    private String location;
    private String contactNumber;
    private String openingHours;

    // store only file names or relative paths
    private String logoPath;
    private String menuImagePath;
	public RestaurantProfile() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestaurantProfile(Long id, User user, String restaurantName, String location, String contactNumber,
			String openingHours, String logoPath, String menuImagePath) {
		super();
		this.id = id;
		this.user = user;
		this.restaurantName = restaurantName;
		this.location = location;
		this.contactNumber = contactNumber;
		this.openingHours = openingHours;
		this.logoPath = logoPath;
		this.menuImagePath = menuImagePath;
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
	public String getLogoPath() {
		return logoPath;
	}
	public void setLogoPath(String logoPath) {
		this.logoPath = logoPath;
	}
	public String getMenuImagePath() {
		return menuImagePath;
	}
	public void setMenuImagePath(String menuImagePath) {
		this.menuImagePath = menuImagePath;
	}
	@Override
	public String toString() {
		return "RestaurantProfile [id=" + id + ", user=" + user + ", restaurantName=" + restaurantName + ", location="
				+ location + ", contactNumber=" + contactNumber + ", openingHours=" + openingHours + ", logoPath="
				+ logoPath + ", menuImagePath=" + menuImagePath + "]";
	}

    // getters and setters
}
