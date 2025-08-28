package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.product;
import com.example.demo.service.productService;

@RestController
public class productController
{
	@Autowired
	productService ps;
	
	@PostMapping("addproduct")
	public String addproduct(@RequestBody product p)
	{
		ps.saveProduct(p);
return"show product info";
	}
	

}
