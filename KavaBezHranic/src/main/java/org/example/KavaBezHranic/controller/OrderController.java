package org.example.KavaBezHranic.controller;

import jakarta.servlet.http.HttpSession;
import org.example.KavaBezHranic.entity.Order;
import org.example.KavaBezHranic.entity.OrderItem;
import org.example.KavaBezHranic.service.CartService;
import org.example.KavaBezHranic.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/objednavka")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService){
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @GetMapping
    public String zobrazFormular(HttpSession session,Model model){
        if(cartService.ziskajKosik(session).isEmpty()){
            return "redirect:/";
        }
        model.addAttribute("polozky",cartService.ziskajKosik(session));
        model.addAttribute("celkovaSuma", cartService.vypocitajCelkovuSumu(session));
        return "objednavka";
    }
    @PostMapping("/odoslat")
    public String odosliObjednavku(@RequestParam("meno") String meno,
                                   @RequestParam("email") String email,
                                   @RequestParam("adresa") String adresa,
                                   HttpSession session,
                                   Model model) {
        Order objednana = orderService.vytvorObjednavku(meno, email, adresa, session);
        model.addAttribute("objednavka", objednana);
        return "potvrdenie";
    }
}
