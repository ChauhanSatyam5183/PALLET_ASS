package com.example.PALLET.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "batches")
@Builder
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batch_id") // ✅ explicit column name
    private Long batchId;

    @Column(name = "mrp", nullable = false)
    private Integer mrp;

    @Column(name = "selling_price", nullable = false)
    private Integer sp;

    @Column(name = "purchase_price", nullable = false)
    private Integer purchasePrice;

    @Column(name = "available_quantity", nullable = false)
    private Integer availableQuantity;

    @Column(name = "inwarded_on")
    private LocalDate inwardedOn;

    @ManyToOne
    @JoinColumn(name = "gtin_id")
    private Gtin gtin;

    public Batch() {}

    public Batch(Long batchId, Integer mrp, Integer sp, Integer purchasePrice,
                 Integer availableQuantity, LocalDate inwardedOn, Gtin gtin) {
        this.batchId = batchId;
        this.mrp = mrp;
        this.sp = sp;
        this.purchasePrice = purchasePrice;
        this.availableQuantity = availableQuantity;
        this.inwardedOn = inwardedOn;
        this.gtin = gtin;
    }

    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }

    public Integer getMrp() { return mrp; }
    public void setMrp(Integer mrp) { this.mrp = mrp; }

    public Integer getSp() { return sp; }
    public void setSp(Integer sp) { this.sp = sp; }

    public Integer getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(Integer purchasePrice) { this.purchasePrice = purchasePrice; }

    public Integer getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; }

    public LocalDate getInwardedOn() { return inwardedOn; }
    public void setInwardedOn(LocalDate inwardedOn) { this.inwardedOn = inwardedOn; }

    public Gtin getGtin() { return gtin; }
    public void setGtin(Gtin gtin) { this.gtin = gtin; }

    // Manual Builder
    public static class Builder {
        private Integer mrp;
        private Integer sp;
        private Integer purchasePrice;
        private Integer availableQuantity;
        private LocalDate inwardedOn;
        private Gtin gtin;

        public Builder mrp(Integer mrp) { this.mrp = mrp; return this; }
        public Builder sp(Integer sp) { this.sp = sp; return this; }
        public Builder purchasePrice(Integer purchasePrice) { this.purchasePrice = purchasePrice; return this; }
        public Builder availableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; return this; }
        public Builder inwardedOn(LocalDate inwardedOn) { this.inwardedOn = inwardedOn; return this; }
        public Builder gtin(Gtin gtin) { this.gtin = gtin; return this; }

        public Batch build() {
            Batch b = new Batch();
            b.setMrp(this.mrp);
            b.setSp(this.sp);
            b.setPurchasePrice(this.purchasePrice);
            b.setAvailableQuantity(this.availableQuantity);
            b.setInwardedOn(this.inwardedOn);
            b.setGtin(this.gtin);
            return b;
        }
    }
}