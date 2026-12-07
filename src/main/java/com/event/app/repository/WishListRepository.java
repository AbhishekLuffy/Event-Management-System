package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.WishList;

public interface WishListRepository extends JpaRepository<WishList, Integer>{

}
