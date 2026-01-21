package com.wgu.d288backend.dto;

import com.wgu.d288backend.entities.Cart;
import com.wgu.d288backend.entities.CartItem;
import com.wgu.d288backend.entities.Customer;
import lombok.Data;

import java.util.Set;

@Data
public class Purchase {

    private Customer customer;

    // Rename 'order' to 'cart' to match Frontend JSON
    private Cart cart;

    // Rename 'orderItems' to 'cartItems' to match Frontend JSON
    private Set<CartItem> cartItems;

}