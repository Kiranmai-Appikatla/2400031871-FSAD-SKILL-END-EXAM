package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "delivery")
public class Delivery
{
    @Id
    private Integer deliveryId;  

    private String name;
    private String status;
    private String address;
    private String phone;

   
    public Delivery() {}

    public Delivery(Integer deliveryId, String name, String status, String address, String phone) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.status = status;
        this.address = address;
        this.phone = phone;
    }


    public Integer getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Integer deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}