package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vehicle {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long userid;
private String vehicleModel;
private String registrationNumber;
private Double batteryCapacityKwh;
private String connectorType;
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
public String getVehicleModel() {
	return vehicleModel;
}
public void setVehicleModel(String vehicleModel) {
	this.vehicleModel = vehicleModel;
}
public String getRegistrationNumber() {
	return registrationNumber;
}
public void setRegistrationNumber(String registrationNumber) {
	this.registrationNumber = registrationNumber;
}
public Double getBatteryCapacityKwh() {
	return batteryCapacityKwh;
}
public void setBatteryCapacityKwh(Double batteryCapacityKwh) {
	this.batteryCapacityKwh = batteryCapacityKwh;
}
public String getConnectorType() {
	return connectorType;
}
public void setConnectorType(String connectorType) {
	this.connectorType = connectorType;
}

}
