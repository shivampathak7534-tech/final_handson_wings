package com.final_handson.SpringBootFinal.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "CART")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CARTID")
    private Integer cartId;

    @Column(name = "TOTALAMOUNT")
    private Double totalAmount;

    @OneToOne(fetch = FetchType.EAGER , cascade = CascadeType.ALL)
    @JoinColumn(name="USERID" , referencedColumnName = "USERID")
    private User1 user;

    @OneToMany(mappedBy = "cartId" , fetch = FetchType.EAGER , cascade = CascadeType.ALL)
    private List<CartProduct> cartProductList;

    public void updateTotalAmount(Double price){
        this.totalAmount += price;
    }


    //GENERATED
    public Cart() {
    }

    public Cart(Integer cartId, Double totalAmount, User1 user, List<CartProduct> cartProductList) {
        this.cartId = cartId;
        this.totalAmount = totalAmount;
        this.user = user;
        this.cartProductList = cartProductList;
    }

    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public User1 getUser() {
        return user;
    }

    public void setUser(User1 user) {
        this.user = user;
    }

    public List<CartProduct> getCartProductList() {
        return cartProductList;
    }

    public void setCartProductList(List<CartProduct> cartProductList) {
        this.cartProductList = cartProductList;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cartId=" + cartId +
                ", totalAmount=" + totalAmount +
                ", user=" + user +
                ", cartProductList=" + cartProductList +
                '}';
    }
}
