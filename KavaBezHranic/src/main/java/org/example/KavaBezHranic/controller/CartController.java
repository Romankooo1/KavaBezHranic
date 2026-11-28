package org.example.KavaBezHranic.controller;

import jakarta.servlet.http.HttpSession;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.service.CartService;
import org.example.KavaBezHranic.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kosik")
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    @GetMapping
    public String zobrazKosik(HttpSession session,Model model) {
        model.addAttribute("polozky", cartService.ziskajKosik(session));
        model.addAttribute("celkovaSuma", cartService.vypocitajCelkovuSumu(session));
        model.addAttribute("pocecVKosiku", cartService.ziskajPocetKusov(session));
        return "kosik";
    }

    @PostMapping("/pridat/{id}")
    public String pridajProdukt(@PathVariable Long id, HttpSession session){
        Product product = productService.ziskajProduktPodlaId(id);
        cartService.pridajDoKosika(product, session);
        return "redirect:/";
    }

    @PostMapping("/odstranit/{id}")
    public String odstranProdukt(@PathVariable Long id, HttpSession session){
        cartService.odstranZKosika(id, session);
        return "redirect:/kosik";
    }

    @PostMapping("/upravit/{id}")
    public String upravMnozstvo(@PathVariable("id") Long productId,
                                @RequestParam("mnozstvo") int mnozstvo,
                                HttpSession session){
        cartService.zmenMnozstvo(productId,mnozstvo,session);
        return "redirect:/kosik";
    }
}

