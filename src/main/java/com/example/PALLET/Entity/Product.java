package com.example.PALLET.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter

@Builder
@Data
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "created_on")
    private LocalDate createdOn;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Gtin> gtins;

    // Default constructor
    public Product() {}

    // All args constructor
    public Product(Long productId, String productName, LocalDate createdOn, List<Gtin> gtins) {
        this.productId = productId;
        this.productName = productName;
        this.createdOn = createdOn;
        this.gtins = gtins;
    }


    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public LocalDate getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDate createdOn) { this.createdOn = createdOn; }

    public List<Gtin> getGtins() { return gtins; }
    public void setGtins(List<Gtin> gtins) { this.gtins = gtins; }


    public static class Builder {
        private String productName;
        private LocalDate createdOn;

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder createdOn(LocalDate createdOn) {
            this.createdOn = createdOn;
            return this;
        }

        public Product build() {
            Product p = new Product();
            p.setProductName(this.productName);
            p.setCreatedOn(this.createdOn);
            return p;
        }
    }
}