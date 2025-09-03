package com.Pratyagra.User_Service.Entities;

import com.Pratyagra.User_Service.DTO.AddressDTO;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity(name="address")
@Table(name = "ADDRESS",indexes = {@Index(name="address_index",columnList = "pincode")})
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long addressId;
    private String country;
    private String state;
    private String district;
    private String streetName;
    private String houseName;
    private String pinCode;

    @ManyToMany(mappedBy = "addressList")
    private List<User> users;

    public Address(){}
    public Address(AddressBuilder builder){
        this.country = builder.country;
        this.district = builder.district;
        this.pinCode = builder.pinCode;
        this.houseName = builder.houseName;
        this.state = builder.state;
        this.streetName = builder.streetName;
        setUsers(builder.users!=null?builder.users:new ArrayList<>());
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getHouseName() {
        return houseName;
    }

    public void setHouseName(String houseName) {
        this.houseName = houseName;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        if(this.users == null){
            this.users = new ArrayList<>();
        }
        for(User u:users){
            this.users.add(u);
        }
    }

    public static class AddressBuilder{
        private Long addressId;
        private String country;
        private String state;
        private String district;
        private String streetName;
        private String houseName;
        private String pinCode;
        private List<User> users;

        public AddressBuilder country(String country){
            this.country = country;
            return this;
        }

        public AddressBuilder state(String state){
            this.state = state;
            return this;
        }
        public AddressBuilder district(String district){
            this.district = district;
            return this;
        }
        public AddressBuilder streetName(String streetName){
            this.streetName = streetName;
            return this;
        }

        public AddressBuilder houseName(String houseName){
            this.houseName = houseName;
            return this;
        }

        public AddressBuilder pinCode(String pinCode){
            this.pinCode = pinCode;
            return this;
        }

        public List<User> getUsers() {
            return users;
        }

        public AddressBuilder users(List<User> users) {
            if(this.users == null){
                this.users = new ArrayList<>();
            }
            for(User u:users){
                this.users.add(u);
            }
            return this;
        }

        public Address build(){
            return new Address(this);
        }

    }
}
