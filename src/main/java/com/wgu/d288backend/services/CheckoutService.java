package com.wgu.d288backend.services;

import com.wgu.d288backend.dto.Purchase;
import com.wgu.d288backend.dto.PurchaseResponse;

public interface CheckoutService {

    PurchaseResponse placeOrder(Purchase purchase);

}