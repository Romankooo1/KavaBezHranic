package org.example.KavaBezHranic.controller;

import org.example.KavaBezHranic.repository.OrderRepository;
import org.example.KavaBezHranic.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;
    private final OrderRepository orderRepository;

    public AdminController(ProductService productService,OrderRepository orderRepository) {
        this.productService = productService;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/sklad")
    public String zobrazSkladObjednavky(Model model){
        model.addAttribute("produkty", productService.ziskajVsetkyProdukty());
        model.addAttribute("objednavky", orderRepository.findAll());
        model.addAttribute("kategorie", productService.ziskajVsetkyKategorie());
        return  "admin-sklad";
    }
    @PostMapping("/sklad/doplnit")
    public String doplnZasoby(@RequestParam("productId") Long productId,
                              @RequestParam("pocetKusov") int pocetKusov){
        productService.doplnSklad(productId, pocetKusov);
        return "redirect:/admin/sklad";
    }

    @PostMapping("/produkt/pridat")
    public String pridajProdukt(@RequestParam("nazov")String nazov,
                                @RequestParam("popis")String popis,
                                @RequestParam("cena")BigDecimal cena,
                                @RequestParam("pocetNaSklade") int pocetNaSklade,
                                @RequestParam("categoryId")Long categoryId){
        productService.pridajNovyProdukt(nazov,popis,cena,pocetNaSklade,categoryId);
        return "redirect:/admin/sklad";
    }
}
