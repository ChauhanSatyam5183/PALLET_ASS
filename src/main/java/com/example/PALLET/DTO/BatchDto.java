package com.example.PALLET.DTO;

import lombok.*;

import java.time.LocalDate;


@Getter
@Setter

@Builder
public class BatchDto {
    private Long batchId;
    private Integer mrp;
    private Integer sp;
    private Integer purchasePrice;
    private Integer availableQuantity;
    private LocalDate inwardedOn;

    // Default Constructor
    public BatchDto() {}

    // All Args Constructor
    public BatchDto(Long batchId, Integer mrp, Integer sp, Integer purchasePrice,
                    Integer availableQuantity, LocalDate inwardedOn) {
        this.batchId = batchId;
        this.mrp = mrp;
        this.sp = sp;
        this.purchasePrice = purchasePrice;
        this.availableQuantity = availableQuantity;
        this.inwardedOn = inwardedOn;
    }

    // Getters and Setters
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

    // Manual Builder
    public static class Builder {
        private Long batchId;
        private Integer mrp;
        private Integer sp;
        private Integer purchasePrice;
        private Integer availableQuantity;
        private LocalDate inwardedOn;

        public Builder batchId(Long batchId) {
            this.batchId = batchId;
            return this;
        }

        public Builder mrp(Integer mrp) {
            this.mrp = mrp;
            return this;
        }

        public Builder sp(Integer sp) {
            this.sp = sp;
            return this;
        }

        public Builder purchasePrice(Integer purchasePrice) {
            this.purchasePrice = purchasePrice;
            return this;
        }

        public Builder availableQuantity(Integer availableQuantity) {
            this.availableQuantity = availableQuantity;
            return this;
        }

        public Builder inwardedOn(LocalDate inwardedOn) {
            this.inwardedOn = inwardedOn;
            return this;
        }

        public BatchDto build() {
            return new BatchDto(batchId, mrp, sp, purchasePrice, availableQuantity, inwardedOn);
        }
    }
}