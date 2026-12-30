package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Chargingsession {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private Long bookingid;
private Long vehicleid;
private Long stationid;
private Double unitsConsumed;
private int durationMinutes;
private String sessionStatus;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Long getBookingid() {
	return bookingid;
}
public void setBookingid(Long bookingid) {
	this.bookingid = bookingid;
}
public Long getVehicleid() {
	return vehicleid;
}
public void setVehicleid(Long vehicleid) {
	this.vehicleid = vehicleid;
}
public Long getStationid() {
	return stationid;
}
public void setStationid(Long stationid) {
	this.stationid = stationid;
}
public Double getUnitsConsumed() {
	return unitsConsumed;
}
public void setUnitsConsumed(Double unitsConsumed) {
	this.unitsConsumed = unitsConsumed;
}
public int getDurationMinutes() {
	return durationMinutes;
}
public void setDurationMinutes(int durationMinutes) {
	this.durationMinutes = durationMinutes;
}
public String getSessionStatus() {
	return sessionStatus;
}
public void setSessionStatus(String sessionStatus) {
	this.sessionStatus = sessionStatus;
}

}
