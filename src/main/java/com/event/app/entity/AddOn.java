package com.event.app.entity;


import java.math.BigDecimal;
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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddOn {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer addOnId;
	
	@Column(nullable = false)
	private String addOnName;
	
	@Column(nullable = true)
	private String description;
	
	@Column(nullable = false)
	private BigDecimal price;
	
	@Column(nullable = false)
	private Boolean isActive = true;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vendor_id", nullable = false)
	private Vendor vendor;
	
//	AddOn	PackageAddOn	@OneToMany	1 : M
//	PackageAddOn	AddOn	@ManyToOne	M : 1
//	AddOn	BookingAddOn	@OneToMany	1 : M
//	BookingAddOn	AddOn	@ManyToOne	M : 1
	
	@OneToMany(mappedBy = "addOn", fetch = FetchType.LAZY)
	private List<PackageAddOn> packageAddOns;

	@OneToMany(mappedBy = "addOn", fetch = FetchType.LAZY)
	private List<BookingAddOn> bookingAddOns;
	
	
}
