package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

}
