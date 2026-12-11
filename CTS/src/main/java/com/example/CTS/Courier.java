package com.example.CTS;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Courier {
    @Id
    private Integer trackingid;
    private String senderName;
    private String receiverNAme;

    private String pickupAddress;
    private String deliveryAddress;
    private double parcelWeight;
    private String deliveryStatus;

    public Courier(Integer trackingid, String senderName, String receiverNAme, String pickupAddress, String deliveryAddress, double parcelWeight, String deliveryStatus) {
        this.trackingid = trackingid;
        this.senderName = senderName;
        this.receiverNAme = receiverNAme;
        this.pickupAddress = pickupAddress;
        this.deliveryAddress = deliveryAddress;
        this.parcelWeight = parcelWeight;
        this.deliveryStatus = deliveryStatus;
    }

    public Courier(){
    }

    public Integer getTrackingid() {
        return trackingid;
    }

    public void setTrackingid(Integer trackingid) {
        trackingid = trackingid;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getReceiverNAme() {
        return receiverNAme;
    }

    public void setReceiverNAme(String receiverNAme) {
        this.receiverNAme = receiverNAme;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress;
    }

    public double getParcelWeight() {
        return parcelWeight;
    }

    public void setParcelWeight(double parcelWeight) {
        this.parcelWeight = parcelWeight;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }
}
