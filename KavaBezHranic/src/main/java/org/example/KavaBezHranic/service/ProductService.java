package org.example.KavaBezHranic.service;

import org.example.KavaBezHranic.entity.Category;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.repository.CategoryRepository;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> ziskajVsetkyProdukty() {
        return productRepository.findAll();
    }

    public List<Product> ziskajProduktyPodlaKategorie(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    public List<Category> ziskajVsetkyKategorie() {
        return categoryRepository.findAll();
    }

    public Product ulozProduct(Product product) {
        return productRepository.save(product);
    }

    public Product ziskajProduktPodlaId(Long id) {
        return productRepository.findById(id).orElseThrow();
    }

    public void doplnSklad(Long productId, int pocetKusov) {
        if (pocetKusov <= 0) {
            return;
        }
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Produkt neexistuje"));
        product.setPocetNaSklade(product.getPocetNaSklade() + pocetKusov);
        productRepository.save(product);
    }

    public void pridajNovyProdukt(String nazov, String popis, BigDecimal cena, int pocetNaSklade,Long categoryId){
      Category category = categoryRepository.findById(categoryId)
              .orElseThrow(()-> new IllegalArgumentException("Kategória neexistuje"));

      Product novyProduct = new Product();
      novyProduct.setNazov(nazov);
      novyProduct.setPopis(popis);
      novyProduct.setCena(cena);
      novyProduct.setPocetNaSklade(pocetNaSklade);
      novyProduct.setCategory(category);

      productRepository.save(novyProduct);
    }
}

