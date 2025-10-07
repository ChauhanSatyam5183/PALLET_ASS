package com.example.PALLET.Controller;

import com.example.PALLET.DTO.GtinDto;
import com.example.PALLET.Entity.Batch;
import com.example.PALLET.Entity.Gtin;
import com.example.PALLET.Entity.Product;
import com.example.PALLET.Repository.BatchRepository;
import com.example.PALLET.Repository.GtinRepository;
import com.example.PALLET.Repository.ProductRepository;
import com.example.PALLET.Service.GtinService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/gtins")
@RequiredArgsConstructor
public class GtinRestController {

    @Autowired
    private GtinService gtinService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private GtinRepository gtinRepository;

    @Autowired
    private BatchRepository batchRepository;


    @PostMapping("/init")
    public ResponseEntity<String> createSampleData() {
        // Create sample products
        Product p1 = new Product.Builder().productName("Product A").createdOn(LocalDate.now()).build();
        Product p2 = new Product.Builder().productName("Product B").createdOn(LocalDate.now()).build();
        productRepository.saveAll(Arrays.asList(p1, p2));

        // Create sample GTINs
        Gtin g1 =new  Gtin.Builder().gtin("G1").product(p1).build();
        Gtin g2 =new Gtin.Builder().gtin("G2").product(p1).build();
        Gtin g3 =new Gtin.Builder().gtin("G3").product(p2).build();
        gtinRepository.saveAll(Arrays.asList(g1, g2, g3));

        // Create sample Batches (matching your assignment table)
        Batch b1 =new Batch.Builder().mrp(100).sp(90).purchasePrice(80).availableQuantity(100)
                .inwardedOn(LocalDate.of(2024, 1, 1)).gtin(g1).build();
        Batch b2 = new Batch.Builder().mrp(100).sp(90).purchasePrice(80).availableQuantity(-200)
                .inwardedOn(LocalDate.of(2024, 2, 1)).gtin(g1).build();
        Batch b3 =new Batch.Builder().mrp(100).sp(90).purchasePrice(80).availableQuantity(90)
                .inwardedOn(LocalDate.of(2024, 3, 1)).gtin(g1).build();
        Batch b4 =new Batch.Builder().mrp(100).sp(90).purchasePrice(80).availableQuantity(0)
                .inwardedOn(LocalDate.of(2024, 4, 1)).gtin(g1).build();

        Batch b5 =new Batch.Builder().mrp(200).sp(180).purchasePrice(150).availableQuantity(110)
                .inwardedOn(LocalDate.of(2024, 5, 1)).gtin(g2).build();
        Batch b6 =new Batch.Builder().mrp(200).sp(180).purchasePrice(150).availableQuantity(-10)
                .inwardedOn(LocalDate.of(2024, 6, 1)).gtin(g2).build();

        Batch b7 =new Batch.Builder().mrp(50).sp(45).purchasePrice(40).availableQuantity(220)
                .inwardedOn(LocalDate.of(2024, 7, 1)).gtin(g3).build();

        batchRepository.saveAll(Arrays.asList(b1, b2, b3, b4, b5, b6, b7));

        return ResponseEntity.ok("✅ Sample data inserted successfully");
    }


    @GetMapping("/{gtin}")
    public ResponseEntity<GtinDto> getByGtin(@PathVariable String gtin) {
        return gtinService.getByGtin(gtin)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @GetMapping("/filter")
    public ResponseEntity<List<GtinDto>> filterGtins() {
        return ResponseEntity.ok(gtinService.filterGtins());
    }
}