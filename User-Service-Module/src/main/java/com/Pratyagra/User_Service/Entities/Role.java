package com.Pratyagra.User_Service.Entities;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity(name = "role")
@Table(name = "ROLE_TABLE",indexes = {@Index(name = "role_idx",columnList = "roleName")})
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID roleId;
    private String roleName;

    @ManyToMany(mappedBy = "roleList")
    private List<User> userList;

    public UUID getRoleId() {
        return roleId;
    }

    public void setRoleId(UUID roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }
}
