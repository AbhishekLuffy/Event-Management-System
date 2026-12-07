package com.event.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.event.app.entity.WishlistItem;

public interface WishListItemRepository extends JpaRepository<WishlistItem, Integer>{

}
