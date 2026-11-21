package org.example.KavaBezHranic.controller;

import jakarta.servlet.http.HttpSession;
import org.example.KavaBezHranic.service.CartService;
import org.example.KavaBezHranic.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ShopController {

    private final ProductService productService;
    private final CartService cartService;

    public ShopController(ProductService productService, CartService cartService){
        this.productService = productService;
        this.cartService = cartService;
    }

    @GetMapping("/")
    public String zobrazKatalog(@RequestParam(required = false) Long kategoriaId, Model model, HttpSession session){
        model.addAttribute("kategorie", productService.ziskajVsetkyKategorie());
        model.addAttribute("pocetVKosiku", cartService.ziskajPocetKusov(session));

    if (kategoriaId != null) {
        model.addAttribute("produkty", productService.ziskajProduktyPodlaKategorie(kategoriaId));
        model.addAttribute("vybranaKategoria", kategoriaId);
    }else{
        model.addAttribute("produkty", productService.ziskajVsetkyProdukty());
    }
    return "index";
    }
}
