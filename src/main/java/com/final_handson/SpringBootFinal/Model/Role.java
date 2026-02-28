package com.final_handson.SpringBootFinal.Model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ROLE")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ROLEID")
    private Integer roleId;
    @Column(name = "ROLENAME")
    private String roleName;

    @ManyToMany(mappedBy = "role" , cascade = CascadeType.ALL)
    private List<User1> user1List= new ArrayList<>();



    //GENERATED
    public Role() {
    }

    public Role(Integer roleId, String roleName, List<User1> user1List) {
        this.roleId = roleId;
        this.roleName = roleName;
        this.user1List = user1List;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public List<User1> getUser1List() {
        return user1List;
    }

    public void setUser1List(List<User1> user1List) {
        this.user1List = user1List;
    }

    @Override
    public String toString() {
        return "Role{" +
                "roleId=" + roleId +
                ", roleName='" + roleName + '\'' +
                ", user1List=" + user1List +
                '}';
    }
}
