package com.sliit.product_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<com.sliit.product_service.Product, Long> {
}