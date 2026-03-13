package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.SupplierOrder;
import com.klu.repo.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {
	@Autowired
	private SupplierRepo supplierRepo;

	@Override
	public SupplierOrder saveOrder(SupplierOrder s) {
		return supplierRepo.save(s);
	}

	@Override
	public List<SupplierOrder> getAllOrders() {
		return supplierRepo.findAll();
	}
	
}
