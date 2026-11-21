package org.example.KavaBezHranic.model;

import org.example.KavaBezHranic.entity.Product;
import java.math.BigDecimal;

public class CartItem {
    private Product product;
    private int mnozstvo;

    public CartItem(Product product, int mnozstvo){
        this.mnozstvo = mnozstvo;
        this.product = product;
    }
    public BigDecimal getMedzisucet(){
        return product.getCena().multiply(BigDecimal.valueOf(mnozstvo));
    }
    public Product getProduct() {return product;}
    public void setProduct(Product product) {this.product = product;}

    public int getMnozstvo()  {return mnozstvo;}
    public void setMnozstvo(int mnozstvo) {this.mnozstvo = mnozstvo;}
}
