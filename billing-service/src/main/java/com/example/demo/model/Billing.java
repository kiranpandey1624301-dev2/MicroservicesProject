package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Billing {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private Long id;
private Long userid;
private Long sessionid;
private Double totalAmount;
private String paymentMode;
private LocalDate billingDate;
private String paymentStatus;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Long getUserid() {
	return userid;
}
public void setUserid(Long userid) {
	this.userid = userid;
}
public Long getSessionid() {
	return sessionid;
}
public void setSessionid(Long sessionid) {
	this.sessionid = sessionid;
}
public Double getTotalAmount() {
	return totalAmount;
}
public void setTotalAmount(Double totalAmount) {
	this.totalAmount = totalAmount;
}
public String getPaymentMode() {
	return paymentMode;
}
public void setPaymentMode(String paymentMode) {
	this.paymentMode = paymentMode;
}
public LocalDate getBillingDate() {
	return billingDate;
}
public void setBillingDate(LocalDate billingDate) {
	this.billingDate = billingDate;
}
public String getPaymentStatus() {
	return paymentStatus;
}
public void setPaymentStatus(String paymentStatus) {
	this.paymentStatus = paymentStatus;
}

}
