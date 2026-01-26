package com.wgu.d288backend.dto;

import com.wgu.d288backend.entities.Cart;
import com.wgu.d288backend.entities.CartItem;
import com.wgu.d288backend.entities.Customer;
import lombok.Data;

import java.util.Set;

@Data
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

}