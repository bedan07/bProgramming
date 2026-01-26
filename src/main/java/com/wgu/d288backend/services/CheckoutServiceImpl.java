package com.wgu.d288backend.services;

import com.wgu.d288backend.dao.CartRepository; // <--- Add this import
import com.wgu.d288backend.dao.CustomerRepository;
import com.wgu.d288backend.dto.Purchase;
import com.wgu.d288backend.dto.PurchaseResponse;
import com.wgu.d288backend.entities.Cart;
import com.wgu.d288backend.entities.CartItem;
import com.wgu.d288backend.entities.Customer;
import com.wgu.d288backend.entities.StatusType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;
    private CartRepository cartRepository; // <--- Added field

    // Updated Constructor to include CartRepository
    public CheckoutServiceImpl(CustomerRepository customerRepository, CartRepository cartRepository) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
    }
    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // Extract data from DTO
        Cart cart = purchase.getCart();
        Customer customer = purchase.getCustomer();
        Set<CartItem> cartItems = purchase.getCartItems();

        // --- validation check ---
        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        // Generate Tracking Number
        String orderTrackingNumber = generateOrderTrackingNumber();

        // FORCE NEW CUSTOMER & NEW CART
        customer.setId(null);
        cart.setId(null);

        // 4. Set up the Cart
        cart.setOrderTrackingNumber(orderTrackingNumber);
        cart.setStatus(StatusType.ordered);

        // 5. Add items to the cart
        if (cartItems != null) {
            cartItems.forEach(item -> {
                cart.add(item);
            });
        }

        // 6. Link Cart to Customer
        customer.add(cart);

        // 7. Save Everything
        customerRepository.save(customer);

        // 8. Return response
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}