package com.final_handson.SpringBootFinal.Model;

import jakarta.persistence.*;

@Entity
@Table(name="CARTPRODUCT")
public class CartProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CARTPRODUCTID")
    private Integer cartProductId;

    @ManyToOne(cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    @JoinColumn(name = "CARTID" , referencedColumnName = "CARTID")
    private Cart cartId;

    @ManyToOne
    @JoinColumn(name="PRODUCTID" , referencedColumnName = "PRODUCTID")
    private Product productId;
    @Column(name="QUANTITY")
    private Integer quantity;

    //GENERATED
    public CartProduct() {
    }

    public CartProduct(Integer cartProductId, Cart cartId, Product productId, Integer quantity) {
        this.cartProductId = cartProductId;
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public Integer getCartProductId() {
        return cartProductId;
    }

    public void setCartProductId(Integer cartProductId) {
        this.cartProductId = cartProductId;
    }

    public Cart getCartId() {
        return cartId;
    }

    public void setCartId(Cart cartId) {
        this.cartId = cartId;
    }

    public Product getProductId() {
        return productId;
    }

    public void setProductId(Product productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "CartProduct{" +
                "cartProductId=" + cartProductId +
                ", cartId=" + cartId +
                ", productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }
}
