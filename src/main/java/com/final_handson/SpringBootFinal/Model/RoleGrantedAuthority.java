package com.final_handson.SpringBootFinal.Model;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

public class RoleGrantedAuthority implements GrantedAuthority {
    String roles;
    public RoleGrantedAuthority(){

    }

    public String getRoles(){
        return roles;
    }
    public void setRoles(String roles){
        this.roles = roles;
    }
    public RoleGrantedAuthority(String roles){
        this.roles = roles;
    }

    @Override
    public String toString() {
        return "RoleGrantedAuthority{" +
                "roles='" + roles + '\'' +
                '}';
    }

    @Override
    public @Nullable String getAuthority() {
        return this.roles;
    }
}
