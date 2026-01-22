package com.wgu.d288backend.controllers;

import com.wgu.d288backend.dto.Purchase;
import com.wgu.d288backend.dto.PurchaseResponse;
import com.wgu.d288backend.services.CheckoutService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    //Part H: URL mapping for placing orders
    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@Valid @RequestBody Purchase purchase) {

        PurchaseResponse purchaseResponse = checkoutService.placeOrder(purchase);

        return purchaseResponse;
    }
}