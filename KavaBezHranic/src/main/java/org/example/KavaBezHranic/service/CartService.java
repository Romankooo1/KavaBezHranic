package org.example.KavaBezHranic.service;

import jakarta.servlet.http.HttpSession;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.model.CartItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private static final String SESSION_CART_KEY = "kosik";

    @SuppressWarnings("unchecked")
    public List<CartItem> ziskajKosik(HttpSession session) {
        List<CartItem>kosik = (List<CartItem>) session.getAttribute(SESSION_CART_KEY);
        if(kosik == null){
            kosik = new ArrayList<>();
            session.setAttribute(SESSION_CART_KEY, kosik);
        }
        return kosik;
    }
    public void pridajDoKosika(Product product,HttpSession session) {
        List<CartItem> kosik = ziskajKosik(session);
        for(CartItem item : kosik){
            if(item.getProduct().getId().equals(product.getId())){
                item.setMnozstvo(item.getMnozstvo() + 1);
                return;
            }
        }
        kosik.add(new CartItem(product, 1));
    }
    public void odstranZKosika(Long productId, HttpSession session){
    List<CartItem>kosik = ziskajKosik(session);
    kosik.removeIf(item -> item.getProduct().getId().equals(productId));
}
public BigDecimal vypocitajCelkovuSumu(HttpSession session) {
    return ziskajKosik(session).stream()
            .map(CartItem::getMedzisucet)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
}
public int ziskajPocetKusov(HttpSession session) {
    return ziskajKosik(session).stream()
            .mapToInt(CartItem::getMnozstvo)
            .sum();
    }
    public void zmenMnozstvo(Long productId, int noveMnozstvo,HttpSession session){
        if(noveMnozstvo <= 0){
            odstranZKosika(productId,session);
            return;
        }
        List<CartItem>kosik =ziskajKosik(session);
        for(CartItem item : kosik){
            if(item.getProduct().getId().equals(productId)){
                item.setMnozstvo(noveMnozstvo);
                return;
            }
        }
    }
}
