package com.event.app.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vendor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer vendorId;
	
	@Column(nullable = false)
	private String businessName;
	
	@Column(nullable = true)
	private String businessDescription;
	
	@Column(nullable = false)
	private String contactNumber;
	
	@Column(nullable = false)
	private String businessAdress;
	
	@Column(nullable = false)
	private Boolean isActive = true;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id",
	            unique = true, nullable = false)
	private User user;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "application_id",
	            unique = true, nullable = false)
	private VendorApplication vendorApplication;
	
	//Vendor	Package	@OneToMany
	@OneToMany(mappedBy = "vendor",fetch = FetchType.LAZY)
	private List<Package> packageList;
	
	//Vendor	AddOn	@OneToMany
	@OneToMany(mappedBy = "vendor",fetch = FetchType.LAZY)
	private List<AddOn> addOn;


	@OneToMany(mappedBy = "vendor",fetch = FetchType.LAZY)
	private List<VendorServiceArea> vendorServiceAreas;

	@OneToMany(mappedBy = "vendor",fetch = FetchType.LAZY)
	private List<BookingItem> bookingItems;

	@OneToMany(mappedBy = "vendor",fetch = FetchType.LAZY)
	private List<Review> reviews;
}
