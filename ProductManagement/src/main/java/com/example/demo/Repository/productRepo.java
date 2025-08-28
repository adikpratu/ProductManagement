package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.product;

public interface productRepo extends JpaRepository<product, Integer> {

}
