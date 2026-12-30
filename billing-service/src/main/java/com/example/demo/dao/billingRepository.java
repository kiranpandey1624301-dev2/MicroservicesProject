package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Billing;

public interface billingRepository extends JpaRepository<Billing, Long>{
}
