package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.SupplierOrder;
import com.klu.service.SupplierService;

@RestController
@RequestMapping("/supplier")
public class SupplierController {
	@Autowired
	private SupplierService supplierService;
	@PostMapping("/saveOrder")
	public ResponseEntity<SupplierOrder> saveOrder(@RequestBody SupplierOrder s){
		return new ResponseEntity<>(supplierService.saveOrder(s),HttpStatus.CREATED);
	}
	@GetMapping("/getorders")
	public ResponseEntity<List<SupplierOrder>> getOrder(){
		return ResponseEntity.ok(supplierService.getAllOrders());
	}
}
