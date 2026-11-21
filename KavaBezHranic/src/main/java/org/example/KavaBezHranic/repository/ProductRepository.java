package org.example.KavaBezHranic.repository;

import org.example.KavaBezHranic.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends  JpaRepository<Product, Long> {

    //Spring Data JPA z názvu tejto metódy automaticky vygeneruje SQL dotaz
    List<Product> findByCategoryId(Long categoryId);
}