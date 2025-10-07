package com.example.PALLET.Repository;

import com.example.PALLET.Entity.Gtin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GtinRepository extends JpaRepository<Gtin, Long> {
    Optional<Gtin> findByGtin(String gtin);
}
