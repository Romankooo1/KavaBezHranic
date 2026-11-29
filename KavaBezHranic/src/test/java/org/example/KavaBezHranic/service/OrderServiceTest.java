package org.example.KavaBezHranic.service;

import org.example.KavaBezHranic.entity.Order;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.model.CartItem;
import org.example.KavaBezHranic.repository.OrderRepository;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpSession;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest{

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CartService cartService;

    @InjectMocks
    private OrderService orderService;

    @Test
    void vytvor_Objednavku_odpocitajKusyZoSkladuAVyprazdnyKosik(){

        MockHttpSession session =new MockHttpSession();
        Product kava = new Product();
        kava.setId(1L);
        kava.setNazov("Espresso Blend");
        kava.setCena(new BigDecimal("20.00"));
        kava.setPocetNaSklade(10);

        CartItem polozka = new CartItem(kava, 3);
        when(cartService.ziskajKosik(session)).thenReturn(List.of(polozka));
        when(cartService.vypocitajCelkovuSumu(session)).thenReturn(new BigDecimal("60.00"));
        when(productRepository.findById(1L)).thenReturn(Optional.of(kava));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Order vysledok = orderService.vytvorObjednavku("Jozef Mrkva", "Mrkva@test.sk", "Trenčín", session);

        assertEquals(7, kava.getPocetNaSklade());
        assertEquals("Jozef Mrkva", vysledok.getMenoZakaznika());
        assertNull(session.getAttribute("kosik"));
        verify(productRepository, times(1)).save(kava);
        verify(orderRepository, times(1)).save(any(Order.class));
    }
}
