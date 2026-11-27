package org.example.KavaBezHranic.service;

import jakarta.servlet.http.HttpSession;
import org.example.KavaBezHranic.entity.Order;
import org.example.KavaBezHranic.entity.OrderItem;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.model.CartItem;
import org.example.KavaBezHranic.repository.OrderRepository;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository,ProductRepository productRepository, CartService cartService){
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.cartService = cartService;
    }

    @Transactional
    public Order vytvorObjednavku(String meno,String email,String adresa, HttpSession session) {
        List<CartItem> kosik = cartService.ziskajKosik(session);

        Order order = new Order();
        order.setMenoZakaznika(meno);
        order.setEmail(email);
        order.setAdresa(adresa);
        order.setCelkovaSuma(cartService.vypocitajCelkovuSumu(session));

        for (CartItem cartItem : kosik) {
            Product product = productRepository.findById(cartItem.getProduct().getId()).orElseThrow();

            int novyStavSkladu = Math.max(0, product.getPocetNaSklade() - cartItem.getMnozstvo());
            product.setPocetNaSklade(novyStavSkladu);
            productRepository.save(product);

            OrderItem orderItem = new OrderItem(product, cartItem.getMnozstvo(),product.getCena());
            order.pridajPolozku(orderItem);
        }
        Order ulozenaObjednavka = orderRepository.save(order);

        session.removeAttribute("kosik");
        return ulozenaObjednavka;
    }
}
