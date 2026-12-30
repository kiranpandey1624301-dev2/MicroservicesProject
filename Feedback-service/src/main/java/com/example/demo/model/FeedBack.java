package com.example.demo.model;

import java.time.LocalDate;

import org.springframework.cglib.core.Local;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FeedBack {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private Long userid;
private  Long stationid;
private Long sessionid;
private int rating;
private String comments;
private LocalDate feedbackDate;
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
public Long getStationid() {
	return stationid;
}
public void setStationid(Long stationid) {
	this.stationid = stationid;
}
public Long getSessionid() {
	return sessionid;
}
public void setSessionid(Long sessionid) {
	this.sessionid = sessionid;
}
public int getRating() {
	return rating;
}
public void setRating(int rating) {
	this.rating = rating;
}
public String getComments() {
	return comments;
}
public void setComments(String comments) {
	this.comments = comments;
}
public LocalDate getFeedbackDate() {
	return feedbackDate;
}
public void setFeedbackDate(LocalDate feedbackDate) {
	this.feedbackDate = feedbackDate;
}


}
