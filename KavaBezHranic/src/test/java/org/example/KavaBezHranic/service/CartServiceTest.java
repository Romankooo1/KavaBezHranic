package org.example.KavaBezHranic.service;

import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.model.CartItem;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CartServiceTest{
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CartService cartService;

    private MockHttpSession session;
    private Product testovaciaKava;

    @BeforeEach
    void setUp() {
        session = new MockHttpSession();
        testovaciaKava = new Product();
        testovaciaKava.setId(1L);
        testovaciaKava.setNazov("Testovacia Arabica");
        testovaciaKava.setCena(new BigDecimal("15.50"));
        testovaciaKava.setPocetNaSklade(10);
    }

    @Test
    void pridajDoKosika_rovnakaKavaDvakrat_zvysiMnozstvoSpocitaSumu(){

        cartService.pridajDoKosika(testovaciaKava, session);
        cartService.pridajDoKosika(testovaciaKava, session);

        List<CartItem> kosik = cartService.ziskajKosik(session);
        assertEquals(1, kosik.size());
        assertEquals(2, kosik.get(0).getMnozstvo());
        assertEquals(new BigDecimal("31.00"),cartService.vypocitajCelkovuSumu(session));
    }

    @Test
    void zmenMnozstvo_naNulu_odstranPolozkuZKosika(){

        cartService.pridajDoKosika(testovaciaKava, session);

        // Zmením množstvo na 0 -> položka musí z košíka zmiznúť
        cartService.zmenMnozstvo(1L, 0, session);

        assertEquals(0, cartService.ziskajKosik(session).size());
        assertEquals(BigDecimal.ZERO, cartService.vypocitajCelkovuSumu(session));
    }
}
