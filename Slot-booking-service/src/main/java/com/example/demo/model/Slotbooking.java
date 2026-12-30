package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Slotbooking {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long userid;
private Long vehicleid;
private Long stationid;
private LocalDate bookingDate;
private String timeSlot;
private String bookingStatus;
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
public LocalDate getBookingDate() {
	return bookingDate;
}
public void setBookingDate(LocalDate bookingDate) {
	this.bookingDate = bookingDate;
}
public String getTimeSlot() {
	return timeSlot;
}
public void setTimeSlot(String timeSlot) {
	this.timeSlot = timeSlot;
}
public String getBookingStatus() {
	return bookingStatus;
}
public void setBookingStatus(String bookingStatus) {
	this.bookingStatus = bookingStatus;
}

}
