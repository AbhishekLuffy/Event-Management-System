
package com.event.app.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "package_add_ons",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"package_id", "add_on_id"}
        )
    }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PackageAddOn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer packageAddOnId;

    // Package relationship pending Praveen's Package entity

    // AddOn relationship pending Praveen's AddOn entity

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id", nullable = false)
    private Package eventPackage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "add_on_id", nullable = false)
    private AddOn addOn;
}
