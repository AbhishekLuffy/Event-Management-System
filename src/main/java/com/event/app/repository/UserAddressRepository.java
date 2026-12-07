package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.UserAddress;

public interface UserAddressRepository extends JpaRepository<UserAddress, Integer>{

}
