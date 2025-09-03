package com.Pratyagra.User_Service.DTO;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.stereotype.Component;

import java.util.Objects;


public class AddressDTO {
    private String country;
    private String state;
    private String district;
    private String streetName;
    private String houseName;
    private String pinCode;

    public AddressDTO(){}
    public AddressDTO(AddressBuilder builder){
        this.setStreetName(builder.streetName);
        this.setState(builder.state);
        this.setCountry(builder.country);
        this.setPinCode(builder.pinCode);
        this.setHouseName(builder.houseName);
        this.setDistrict(builder.district);
        this.setStreetName(builder.houseName);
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

    public static class AddressBuilder{
        private String country;
        private String state;
        private String district;
        private String streetName;
        private String houseName;
        private String pinCode;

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

        public AddressDTO build(){
            return new AddressDTO(this);
        }
    }
}
