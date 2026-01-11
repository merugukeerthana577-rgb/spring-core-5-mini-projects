package com.student.model;

public class Address {
    private String houseNo;
    private String street;
    private String city;
    private String pincode;

    // Setters
    public void setHouseNo(String houseNo) { this.houseNo = houseNo; }
    public void setStreet(String street) { this.street = street; }
    public void setCity(String city) { this.city = city; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    @Override
    public String toString() {
        return houseNo + ", " + street + ", " + city + " - " + pincode;
    }
}
