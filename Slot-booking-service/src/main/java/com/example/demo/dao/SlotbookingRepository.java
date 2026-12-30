package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Slotbooking;

public interface SlotbookingRepository extends JpaRepository<Slotbooking, Long> {
}
