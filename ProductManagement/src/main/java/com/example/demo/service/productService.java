package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.productRepo;
import com.example.demo.entity.product;

@Service
public class productService {
	@Autowired
	productRepo pr;

	public void saveProduct(product p)

	{
		pr.save(p);

	}

}