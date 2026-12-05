package com.example.d288.services;

import com.example.d288.dao.CustomerRepository;
import com.example.d288.dao.ExcursionRepository;
import com.example.d288.dao.VacationRepository;
import com.example.d288.entities.Cart;
import com.example.d288.entities.CartItem;
import com.example.d288.entities.Customer;
import com.example.d288.entities.Excursion;
import com.example.d288.entities.StatusType;
import com.example.d288.entities.Vacation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;
    private final VacationRepository vacationRepository;
    private final ExcursionRepository excursionRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository,
                               VacationRepository vacationRepository,
                               ExcursionRepository excursionRepository) {
        this.customerRepository = customerRepository;
        this.vacationRepository = vacationRepository;
        this.excursionRepository = excursionRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Long customerId = purchase.getCustomer().getId();
        Customer customer = customerRepository.getReferenceById(customerId);

        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        // tracking number
        String orderTrackingNumber = UUID.randomUUID().toString();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // status
        cart.setStatus(StatusType.ordered);

        // total for package_price
        BigDecimal packageTotal = BigDecimal.ZERO;

        // link cart items -> cart, vacation, excursions + compute total
        for (CartItem item : cartItems) {
            item.setCart(cart);

            Long vacationId = (item.getVacation() != null) ? item.getVacation().getId() : null;
            if (vacationId == null) {
                throw new RuntimeException("CartItem vacation id is missing");
            }

            Vacation managedVacation = vacationRepository.getReferenceById(vacationId);
            item.setVacation(managedVacation);

            // add vacation price
            if (managedVacation.getTravelPrice() != null) {
                packageTotal = packageTotal.add(managedVacation.getTravelPrice());
            }

            Set<Excursion> managedExcursions = new HashSet<>();
            if (item.getExcursions() != null) {
                for (Excursion ex : item.getExcursions()) {
                    if (ex.getId() != null) {
                        Excursion managedEx = excursionRepository.getReferenceById(ex.getId());
                        managedExcursions.add(managedEx);

                        // add excursion price
                        if (managedEx.getExcursion_price() != null) {
                            packageTotal = packageTotal.add(managedEx.getExcursion_price());
                        }
                    }
                }
            }
            item.setExcursions(managedExcursions);
        }

        // set package price on cart so it persists to carts.package_price
        cart.setPackage_price(packageTotal);

        cart.setCartItems(cartItems);
        cart.setCustomer(customer);
        addCartToCustomer(customer, cart);

        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }

    private void addCartToCustomer(Customer customer, Cart cart) {
        Set<Cart> carts = customer.getCarts();
        if (carts == null) {
            carts = new HashSet<>();
            customer.setCarts(carts);
        }
        carts.add(cart);
    }
}