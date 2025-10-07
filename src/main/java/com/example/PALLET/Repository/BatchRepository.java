package com.example.PALLET.Repository;

import com.example.PALLET.Entity.Batch;
import com.example.PALLET.Entity.Gtin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByGtin(Gtin gtin);
    List<Batch> findByGtinAndAvailableQuantityGreaterThan(Gtin gtin, int qty);
}
