package com.klu.service;

import java.util.List;

import com.klu.model.SupplierOrder;

public interface SupplierService {
	SupplierOrder saveOrder(SupplierOrder s);
	List<SupplierOrder> getAllOrders();
}
