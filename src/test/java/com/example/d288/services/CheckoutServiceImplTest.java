package com.example.d288.services;

import com.example.d288.dao.CustomerRepository;
import com.example.d288.dao.VacationRepository;
import com.example.d288.dao.ExcursionRepository;
import com.example.d288.entities.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CheckoutServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private VacationRepository vacationRepository;

    @Mock
    private ExcursionRepository excursionRepository;

    @InjectMocks
    private CheckoutServiceImpl checkoutService;

    @Test
    void placeOrder_calculatesCorrectTotal() {

        // Arrange
        Customer customer = new Customer();
        customer.setId(1L);

        Vacation vacation = new Vacation();
        vacation.setId(1L);
        vacation.setTravelPrice(new BigDecimal("500.00"));

        Excursion excursion = new Excursion();
        excursion.setId(1L);
        excursion.setExcursion_price(new BigDecimal("100.00"));

        Cart cart = new Cart();

        CartItem item = new CartItem();
        item.setVacation(vacation);
        item.setExcursions(Set.of(excursion));

        Purchase purchase = new Purchase();
        purchase.setCustomer(customer);
        purchase.setCart(cart);
        purchase.setCartItems(Set.of(item));

        when(customerRepository.getReferenceById(1L))
                .thenReturn(customer);

        when(vacationRepository.getReferenceById(1L))
                .thenReturn(vacation);

        when(excursionRepository.getReferenceById(1L))
                .thenReturn(excursion);

        // Act
        checkoutService.placeOrder(purchase);

        // Assert
        assertEquals(
                new BigDecimal("600.00"),
                cart.getPackage_price()
        );
    }
}
