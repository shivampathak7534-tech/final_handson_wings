package com.final_handson.SpringBootFinal.Model;

import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "USER1")
public class User1 implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="USERID")
    private Integer userId;
    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "PASSWORD")
    private String userPassword;

    @OneToMany(mappedBy = "sellerId" , cascade = CascadeType.ALL)
    private List<Product> productList;

    @ManyToMany(cascade = CascadeType.ALL , fetch = FetchType.EAGER)
    @JoinTable(name = "USERROLE" , joinColumns = @JoinColumn(name = "USERID") , inverseJoinColumns = @JoinColumn(name = "ROLEID"))
    private Set<Role> role;

    @OneToOne(mappedBy = "user")
    private Cart cartId;



    //GENERATED
    public User1() {
    }

    public User1(Integer userId, String userName, String userPassword, List<Product> productList, Set<Role> role, Cart cartId) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.productList = productList;
        this.role = role;
        this.cartId = cartId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public Set<Role> getRole() {
        return role;
    }

    public void setRole(Set<Role> role) {
        this.role = role;
    }

    public Cart getCartId() {
        return cartId;
    }

    public void setCartId(Cart cartId) {
        this.cartId = cartId;
    }

    @Override
    public String toString() {
        return "User1{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userPassword='" + userPassword + '\'' +
                ", productList=" + productList +
                ", role=" + role +
                ", cartId=" + cartId +
                '}';
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return this.role.stream().map(r->new RoleGrantedAuthority(r.name())).collect(Collectors.toList());
          return this.role.stream().map(r->new RoleGrantedAuthority(r.getRoleName())).collect(Collectors.toList());
    }

    @Override
    public @Nullable String getPassword() {
        return this.userPassword;
    }

    @Override
    public String getUsername() {
        return this.userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}