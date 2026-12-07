package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.PasswordResetOtp;

public interface PasswordResetOtpRepository extends JpaRepository<PasswordResetOtp, Integer>{

}
