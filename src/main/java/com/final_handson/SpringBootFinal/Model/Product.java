package com.final_handson.SpringBootFinal.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="PRODUCT")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="PRODUCTID")
    private Integer productId;

    @Column(name = "PRODUCTNAME")
    private String productName;

    @Column(name = "PRICE")
    private Double price;

    @ManyToOne
    @JoinColumn(name = "SELLERID" , referencedColumnName = "USERID")
    @JsonIgnore
    private User1 sellerId;

    @ManyToOne
    @JoinColumn(name = "CATEGORYID" , referencedColumnName = "CATEGORYID")
    private Category categoryId;

    @JsonIgnore
    @OneToMany(mappedBy = "productId")
    List<CartProduct> cartProductList;


    //GENERATED
    public Product() {
    }

    public Product(Integer productId, String productName, Double price, User1 sellerId, Category categoryId, List<CartProduct> cartProductList) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.sellerId = sellerId;
        this.categoryId = categoryId;
        this.cartProductList = cartProductList;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public User1 getSellerId() {
        return sellerId;
    }

    public void setSellerId(User1 sellerId) {
        this.sellerId = sellerId;
    }

    public Category getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Category categoryId) {
        this.categoryId = categoryId;
    }

    public List<CartProduct> getCartProductList() {
        return cartProductList;
    }

    public void setCartProductList(List<CartProduct> cartProductList) {
        this.cartProductList = cartProductList;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", sellerId=" + sellerId +
                ", categoryId=" + categoryId +
                ", cartProductList=" + cartProductList +
                '}';
    }
}
