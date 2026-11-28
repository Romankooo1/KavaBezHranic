package org.example.KavaBezHranic.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = " categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazov;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Product> products;

    public Category(){
    }
    public Category(String nazov){
        this.nazov =nazov;
    }
    public Long getId() {return id; }
    public void setId(Long id) {this.id =id;}

    public String getNazov() { return nazov;}
    public void setNazov(String nazov) { this.nazov =nazov;}

    public List<Product> getProducts() {return products;}
    public void setProducts(List<Product>products) { this.products = products;}
}
