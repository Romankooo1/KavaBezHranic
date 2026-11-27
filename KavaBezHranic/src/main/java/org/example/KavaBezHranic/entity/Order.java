package org.example.KavaBezHranic.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String menoZakaznika;
    private String email;
    private String adresa;
    private BigDecimal celkovaSuma;
    private LocalDateTime datumVytvorenia;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> polozky =new ArrayList<>();

    public Order(){
        this.datumVytvorenia = LocalDateTime.now();
    }
    public void pridajPolozku(OrderItem item){
        polozky.add(item);
        item.setOrder(this);
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id =id;}

    public String getMenoZakaznika() {return menoZakaznika;}
    public void setMenoZakaznika (String menoZakaznika) {this.menoZakaznika = menoZakaznika;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getAdresa() {return adresa;}
    public void setAdresa(String adresa){this.adresa = adresa;}

    public BigDecimal getCelkovaSuma() {return celkovaSuma;}
    public void setCelkovaSuma(BigDecimal celkovaSuma) {this.celkovaSuma = celkovaSuma;}

    public LocalDateTime getDatumVytvorenia() {return datumVytvorenia;}
    public void setDatumVytvorenia(LocalDateTime datumVytvorenia) {this.datumVytvorenia = datumVytvorenia;}

    public List<OrderItem> getPolozky() {return polozky;}
    public void setPolozky(List<OrderItem>polozky) {this.polozky = polozky;}
}
