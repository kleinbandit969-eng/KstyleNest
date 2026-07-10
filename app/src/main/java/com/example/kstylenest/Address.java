package com.example.kstylenest;

import java.io.Serializable;

public class Address implements Serializable {
    private String id;
    private String label; // Home, Work, etc.
    private String fullName;
    private String phone;
    private String street;
    private String city;
    private boolean isDefault;

    public Address(String id, String label, String fullName, String phone, String street, String city, boolean isDefault) {
        this.id = id;
        this.label = label;
        this.fullName = fullName;
        this.phone = phone;
        this.street = street;
        this.city = city;
        this.isDefault = isDefault;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public boolean isDefault() { return isDefault; }
    public void setDefault(boolean aDefault) { isDefault = aDefault; }
}
