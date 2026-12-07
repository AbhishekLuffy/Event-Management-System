package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Integer>{

}
