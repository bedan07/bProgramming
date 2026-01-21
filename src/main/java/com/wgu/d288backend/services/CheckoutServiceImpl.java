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
        // 1. Extract data from DTO
        Cart cart = purchase.getCart();
        Customer customer = purchase.getCustomer();
        Set<CartItem> cartItems = purchase.getCartItems();

        // 2. Generate Tracking Number
        String orderTrackingNumber = generateOrderTrackingNumber();

        // check if the customer exists in the database
        if (customer.getId() != null && customerRepository.existsById(customer.getId())) {
            // --- EXISTING CUSTOMER ---
            Customer dbCustomer = customerRepository.findById(customer.getId()).orElse(null);

            if (dbCustomer != null) {
                // Update customer details with latest info from form
                dbCustomer.setAddress(customer.getAddress());
                dbCustomer.setPostal_code(customer.getPostal_code());
                dbCustomer.setPhone(customer.getPhone());

                // Check if this customer already owns this SPECIFIC cart
                Cart cartToUpdate = null;

                // Only search if the incoming ID is valid (not null and not 0)
                // We treat ID 0 as "New" to avoid the StaleObject error
                if (cart.getId() != null && cart.getId() != 0) {
                    for (Cart c : dbCustomer.getCarts()) {
                        if (c.getId().equals(cart.getId())) {
                            cartToUpdate = c;
                            break;
                        }
                    }
                }

                if (cartToUpdate != null) {
                    // OPTION A: UPDATE EXISTING CART
                    // We found a matching cart in the DB, so we update that managed instance
                    cartToUpdate.setOrderTrackingNumber(orderTrackingNumber);
                    cartToUpdate.setStatus(StatusType.ordered);

                    // (Existing items are likely already in DB, so we don't re-add to avoid duplicates)
                } else {
                    // OPTION B: CREATE NEW CART
                    // CRITICAL FIX: Wipe the ID (set to null) so Hibernate knows to INSERT a new row
                    // instead of trying to update "Cart ID 0".
                    cart.setId(null);

                    cart.setOrderTrackingNumber(orderTrackingNumber);
                    cart.setStatus(StatusType.ordered);

                    if (cartItems != null) {
                        cartItems.forEach(item -> {
                            // item.setId(null); // Optional extra safety, usually not needed
                            cart.add(item);
                        });
                    }

                    // Add this brand new cart to the existing customer
                    dbCustomer.add(cart);
                }

                // Save the customer (cascades changes to carts)
                customerRepository.save(dbCustomer);
            }

        } else {
            // --- NEW CUSTOMER ---
            // Wipe IDs to ensure everything is inserted as new
            customer.setId(null);
            cart.setId(null);

            cart.setOrderTrackingNumber(orderTrackingNumber);
            cart.setStatus(StatusType.ordered);

            if (cartItems != null) {
                cartItems.forEach(item -> cart.add(item));
            }

            customer.add(cart);
            customerRepository.save(customer);
        }

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}