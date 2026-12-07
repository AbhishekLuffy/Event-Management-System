package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer>{

}
