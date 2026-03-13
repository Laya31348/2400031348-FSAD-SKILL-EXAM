package com.klu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.model.SupplierOrder;

@Repository
public interface SupplierRepo extends JpaRepository<SupplierOrder, Long> {

}
