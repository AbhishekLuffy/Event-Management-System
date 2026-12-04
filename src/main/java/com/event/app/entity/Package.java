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
public class Package {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer packageId;
	
	@Column(nullable = false)
	private String packageName;
	
	@Column(nullable = false)
	private String description;
	
	@Column(nullable = false)
	private BigDecimal basePrice;
	
	@Column(nullable = false)
	private Integer minGuestCount;
	
	@Column(nullable = false)
	private Integer maxGuestCount;
	
	@Column(nullable = false)
	private Integer durationInHours;
	
	@Column(nullable = true)
	private String imageUrl;
	
	@Column(nullable = false)
	private Boolean isActive = true;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vendor_id", nullable = false)
	private Vendor vendor;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", nullable = false)
	private Category category;
	
//	Package	PackageAddOn	@OneToMany	1 : M
//	PackageAddOn	Package	@ManyToOne	M : 1
//	Package	BookingItem	@OneToMany	1 : M
//	BookingItem	Package	@ManyToOne	M : 1
//	Package	WishlistItem	@OneToMany	1 : M
//	WishlistItem	Package	@ManyToOne	M : 1
	
	@OneToMany(mappedBy = "eventPackage",fetch = FetchType.LAZY)
	private List<PackageAddOn> packageAddOns;

	@OneToMany(mappedBy = "eventPackage",fetch = FetchType.LAZY)
	private List<BookingItem> bookingItems;

	@OneToMany(mappedBy = "eventPackage",fetch = FetchType.LAZY)
	private List<WishlistItem> wishlistItems;
}
