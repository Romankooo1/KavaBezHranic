package org.example.KavaBezHranic.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int mnozstvo;
    private BigDecimal cenaZaKus;

    public OrderItem() {}

    public OrderItem(Product product,int mnozstvo, BigDecimal cenaZaKus){
        this.product = product;
        this.mnozstvo = mnozstvo;
        this.cenaZaKus = cenaZaKus;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Order getOrder() {return order;}
    public void setOrder(Order order) {this.order = order;}

    public Product getProduct() {return product;}
    public void setProduct(Product product) {this.product = product;}

    public int getMnozstvo() {return mnozstvo;}
    public void setMnozstvo(int mnozstvo) {this.mnozstvo = mnozstvo;}

    public BigDecimal getCenaZaKus() {return cenaZaKus;}
    public void setCenaZaKus(BigDecimal cenaZaKus) { this.cenaZaKus = cenaZaKus;}
}
