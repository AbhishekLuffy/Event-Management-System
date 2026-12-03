package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Integer> {

}
