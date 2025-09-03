package com.Pratyagra.User_Service.DTO;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


public class UserDTO {
    private Long userId;
    private String userName;
    private String password;
    private String emailId;
    private String phoneNumber;
    private List<AddressDTO> addressList;


    public UserDTO(){}
    public UserDTO(UserDTOBuilder builder){
        this.setUserId(builder.userID);
        this.setPassword(builder.password);
        this.setUserName(builder.userName);
        this.setEmailId(builder.emailId);
        this.setPhoneNumber(builder.phoneNumber);
        this.setAddressList(builder.addressList);

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserDTO that = (UserDTO) o;
        return Objects.equals(userName, that.userName) && Objects.equals(emailId, that.emailId) && Objects.equals(phoneNumber, that.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, emailId, phoneNumber);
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

    public List<AddressDTO> getAddressList() {
        return addressList;
    }

    public void setAddressList(List<AddressDTO> addressList) {
        if(this.addressList == null){
            this.addressList = new ArrayList<>();
        }
        for(AddressDTO aDTO:addressList){
            this.addressList.add(aDTO);
        }
    }

    public static class UserDTOBuilder{
        private Long userID;
        private String userName;
        private String password;
        private String emailId;
        private String phoneNumber;
        private List<AddressDTO> addressList;

        public UserDTOBuilder username(String userName){
            this.userName = userName;
            return this;
        }

        public UserDTOBuilder password(String password){
            this.password = password;
            return this;
        }
        public UserDTOBuilder emailId(String email){
            this.emailId = email;
            return this;
        }

        public UserDTOBuilder phoneNumber(String phoneNumber){
            this.phoneNumber = phoneNumber;
            return this;
        }
        public UserDTOBuilder address(List<AddressDTO>addressList){
            if(this.addressList == null){
                this.addressList = new ArrayList<>();
            }
            for(AddressDTO address:addressList){
                this.addressList.add(address);
            }
            return this;
        }

        public UserDTOBuilder userID(Long userID){
            this.userID = userID;
            return this;
        }
        public UserDTO build(){
            return new UserDTO(this);
        }
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }


}
