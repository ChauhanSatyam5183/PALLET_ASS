package com.example.PALLET.Service;

import com.example.PALLET.DTO.BatchDto;
import com.example.PALLET.DTO.GtinDto;
import com.example.PALLET.Entity.Batch;
import com.example.PALLET.Entity.Gtin;
import com.example.PALLET.Repository.BatchRepository;
import com.example.PALLET.Repository.GtinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GtinService {

    @Autowired
    private GtinRepository gtinRepository;

    @Autowired
    private BatchRepository batchRepository;

    /**
     * 2️⃣ Get GTIN details with all batches
     */
    public Optional<GtinDto> getByGtin(String gtinStr) {
        return gtinRepository.findByGtin(gtinStr).map(gtin -> {
            List<Batch> batches = batchRepository.findByGtin(gtin);

            List<BatchDto> batchDtos = batches.stream()
                    .map(this::toDto)
                    .collect(Collectors.toList());

            return new GtinDto.Builder()
                    .gtin(gtin.getGtin())
                    .productId(gtin.getProduct() != null ? gtin.getProduct().getProductId() : null)
                    .productName(gtin.getProduct() != null ? gtin.getProduct().getProductName() : null)
                    .batches(batchDtos)
                    .build();
        });
    }

    /**
     * 3️⃣ Filter GTINs based on:
     *   a. Include all batches with positive quantity
     *   b. For non-positive batches, include only the latest inwardedOn batch
     */
    public List<GtinDto> filterGtins() {
        List<Gtin> gtins = gtinRepository.findAll();
        List<GtinDto> result = new ArrayList<>();

        for (Gtin gtin : gtins) {
            List<Batch> allBatches = batchRepository.findByGtin(gtin);

            // 1. Collect batches with positive quantity
            List<Batch> positive = allBatches.stream()
                    .filter(b -> b.getAvailableQuantity() != null && b.getAvailableQuantity() > 0)
                    .collect(Collectors.toList());

            // 2. Collect non-positive batches (0 or negative)
            List<Batch> nonPositive = allBatches.stream()
                    .filter(b -> b.getAvailableQuantity() == null || b.getAvailableQuantity() <= 0)
                    .collect(Collectors.toList());

            List<Batch> selected = new ArrayList<>();

            // Include all positive batches
            selected.addAll(positive);

            // Include only the latest non-positive batch (based on inwardedOn)
            if (!nonPositive.isEmpty()) {
                nonPositive.sort(Comparator.comparing(Batch::getInwardedOn,
                        Comparator.nullsLast(Comparator.naturalOrder())).reversed());
                selected.add(nonPositive.get(0));
            }

            // Build DTO only if there is data to return
            if (!selected.isEmpty()) {
                List<BatchDto> batchDtos = selected.stream()
                        .map(this::toDto)
                        .collect(Collectors.toList());

                GtinDto dto =new GtinDto.Builder()
                        .gtin(gtin.getGtin())
                        .productId(gtin.getProduct() != null ? gtin.getProduct().getProductId() : null)
                        .productName(gtin.getProduct() != null ? gtin.getProduct().getProductName() : null)
                        .batches(batchDtos)
                        .build();

                result.add(dto);
            }
        }

        return result;
    }

    /**
     * Helper: Convert Batch entity to BatchDto
     */
    private BatchDto toDto(Batch b) {
        return new BatchDto.Builder()
                .batchId(b.getBatchId())
                .mrp(b.getMrp())
                .sp(b.getSp())
                .purchasePrice(b.getPurchasePrice())
                .availableQuantity(b.getAvailableQuantity())
                .inwardedOn(b.getInwardedOn())
                .build();
    }
}
