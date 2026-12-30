package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Station {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String stationName;
private String location;
private String chargerType;
private Double powerRatingKw;
private Double ratePerUnit;
private String status;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getStationName() {
	return stationName;
}
public void setStationName(String stationName) {
	this.stationName = stationName;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public String getChargerType() {
	return chargerType;
}
public void setChargerType(String chargerType) {
	this.chargerType = chargerType;
}
public Double getPowerRatingKw() {
	return powerRatingKw;
}
public void setPowerRatingKw(Double powerRatingKw) {
	this.powerRatingKw = powerRatingKw;
}
public Double getRatePerUnit() {
	return ratePerUnit;
}
public void setRatePerUnit(Double ratePerUnit) {
	this.ratePerUnit = ratePerUnit;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}
