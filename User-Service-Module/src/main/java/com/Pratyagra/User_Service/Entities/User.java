package com.Pratyagra.User_Service.Entities;

import jakarta.persistence.*;
import org.springframework.lang.NonNull;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name="User")
@Table(name="USER_TABLE",indexes = {@Index(name="user_index",columnList = "userId,userName")},uniqueConstraints = {
        @UniqueConstraint(name = "user_unique_contraint",columnNames = {"userName","phoneNumber"})
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;
    @NonNull
    private String userName;
    @NonNull
    private String password;
    @NonNull
    private String emailId;
    @NonNull
    private String phoneNumber;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "USER_ADDRESS_JOIN",joinColumns = {@JoinColumn(name="user_add_join",referencedColumnName = "userId")},
            inverseJoinColumns = {@JoinColumn(name = "add_user_join",referencedColumnName = "addressId")})
    private List<Address> addressList;



    public User(){}
    public User(UserBuilder builder){
        this.setUserName(builder.userName);
        this.setPassword(builder.password);
        this.setEmailId(builder.emailId);
        this.setPhoneNumber(builder.phoneNumber);
        setAddressList(builder.addressList);
        this.userId = builder.userId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Address> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<Address> addressList) {
        if(this.addressList==null){
            this.addressList = new ArrayList<>();
        }
        this.addressList.addAll(addressList);
    }



    public static class UserBuilder{
        private Long userId;
        private String userName;
        private String password;
        private String emailId;
        private String phoneNumber;
        private List<Address> addressList;

        public UserBuilder userId(Long userId){
            this.userId = userId;
            return this;
        }


        public UserBuilder username(String userName){
            this.userName = userName;
            return this;
        }
        public UserBuilder password(String password){
            this.password = password;
            return this;
        }
        public UserBuilder emailId(String email){
            this.emailId = email;
            return this;
        }

        public UserBuilder phoneNumber(String phoneNumber){
            this.phoneNumber = phoneNumber;
            return this;
        }

        public UserBuilder address(List<Address>addressList){
            if(this.addressList==null){
                this.addressList = new ArrayList<>();
            }
            for(Address add:addressList){
                this.addressList.add(add);
            }
            return this;
        }

        public User build(){
            return new User(this);
        }
    }
}
