package com.emmanuelanene.BukaExpress.cart.services;

import com.emmanuelanene.BukaExpress.cart.dtos.CartDTO;
import com.emmanuelanene.BukaExpress.response.Response;

public interface CartService {
    Response<?> addItemToCart(CartDTO cartDTO);
    Response<?> incrementItem(Long menuId);
    Response<?> decrementItem(Long menuId);
    Response<?> removeItem(Long cartItemId);
    Response<CartDTO> getShoppingCart();
    Response<?> clearShoppingCart();
}
