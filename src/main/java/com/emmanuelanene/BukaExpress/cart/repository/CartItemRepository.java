package com.emmanuelanene.BukaExpress.cart.repository;

import com.emmanuelanene.BukaExpress.cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
