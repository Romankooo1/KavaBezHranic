package org.example.KavaBezHranic.config;

import org.example.KavaBezHranic.entity.Category;
import org.example.KavaBezHranic.entity.Product;
import org.example.KavaBezHranic.repository.CategoryRepository;
import org.example.KavaBezHranic.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataInitializer(CategoryRepository categoryRepository, ProductRepository productRepository){
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }
    @Override
    public void run(String...args){
        if(categoryRepository.count()==0){
            Category zrnkova = categoryRepository.save(new Category("Zrnková káva"));
            Category kavovary = categoryRepository.save(new Category("Kávovary"));
            Category prislusenstvo = categoryRepository.save(new Category("Príslušenstvo"));

            productRepository.save(new Product(
                    "Davidoff Espresso 57, 1 000 g",
                    "Káva – zrnková, 100 % Arabica, pôvod Južná Amerika,miesto praženia Nemecko.",
                    new BigDecimal("30.90"),
                    50,
                    zrnkova
            ));
            productRepository.save(new Product(
                    "Davidoff Café Créma Intense, 1000 g",
                    "Káva – zrnková, zmes kávových odrôd, zmes rôzneho pôvodu, miesto praženia Nemecko.",
                    new BigDecimal("30.90"),
                    50,
                    zrnkova
            ));
            productRepository.save(new Product(
                    "De'Longhi Magnifica Evo ECAM 290.61.B",
                    "Automatický kávovar – príkon 1450 W, tlak 15 bar, objem nádržky na vodu 1,8 l, automatické vypnutie, možnosť prípravy dvoch šálok naraz, pripravuje nápoj jedným stlačením.",
                    new BigDecimal("444.33"),
                    25,
                    kavovary
            ));
            productRepository.save(new Product(
                    "Odvápňovací prostriedok De'Longhi Decalk Care",
                    "Odvápňovač – tekutý, na 5 odvápňovacích cyklov, objem 0,5 l.",
                    new BigDecimal("10.90"),
                    50,
                    prislusenstvo
            ));

            System.out.println("E-shop Káva Bez Hranic bol úspešne naskladený počiatočnými produktmi");
        }
    }
}
