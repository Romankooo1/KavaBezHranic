package org.example.KavaBezHranic.controller;

import org.example.KavaBezHranic.entity.Category;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.example.KavaBezHranic.service.ProductService;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductRestController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    public ProductRestController(ProductService productService,ProductRepository productRepository){
        this.productRepository = productRepository;
        this.productService = productService;
    }

    @GetMapping("/produkty")
    public List<Product> ziskajVsetkyProduktyJson(){
        return productService.ziskajVsetkyProdukty();
    }

    @GetMapping("/produkty/{id}")
    public ResponseEntity<Product> ziskajProduktPodlaId(@PathVariable("id") Long id){
        return productRepository.findById(id)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/kategorie")
    public List<Category> ziskajVsetkyKategorieJson(){
        return productService.ziskajVsetkyKategorie();
    }
}
