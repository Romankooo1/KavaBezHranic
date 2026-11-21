package org.example.KavaBezHranic.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nazov;

    @Column(length = 1000)
    private String popis;

    private BigDecimal cena;

    private int pocetNaSklade;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Product(){
    }
    public Product(String nazov, String popis, BigDecimal cena, int pocetNaSklade, Category category){
        this.nazov = nazov;
        this.popis = popis;
        this.cena = cena;
        this.pocetNaSklade = pocetNaSklade;
        this.category = category;
    }
    public Long getId() {return id;};
    public void setId(Long id) { this.id = id;}
    
    public String getNazov() {return nazov;}
    public void setNazov(String nazov) {this.nazov = nazov;}
    
    public String getPopis() {return popis;}
    public void setPopis(String popis) {this.popis = popis;}
    
    public BigDecimal getCena() {return cena;}
    public void setCena(BigDecimal cena) { this.cena = cena;}

    public int getPocetNaSklade() {return pocetNaSklade;}
    public void setPocetNaSklade(int pocetNaSklade) {this.pocetNaSklade = pocetNaSklade;}

    public Category getCategory() {return category;}
    public void setCategory(Category category) {this.category = category;}
}