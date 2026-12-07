package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer>{

}
