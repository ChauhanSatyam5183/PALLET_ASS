package com.example.PALLET.DTO;

import lombok.*;
import java.util.List;


@Getter
@Setter

@Builder
public class GtinDto {
    private String gtin;
    private Long productId;
    private String productName;
    private List<BatchDto> batches;

    // Default Constructor
    public GtinDto() {}

    // All Args Constructor
    public GtinDto(String gtin, Long productId, String productName, List<BatchDto> batches) {
        this.gtin = gtin;
        this.productId = productId;
        this.productName = productName;
        this.batches = batches;
    }

    // Getters and Setters
    public String getGtin() { return gtin; }
    public void setGtin(String gtin) { this.gtin = gtin; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public List<BatchDto> getBatches() { return batches; }
    public void setBatches(List<BatchDto> batches) { this.batches = batches; }

    // Manual Builder
    public static class Builder {
        private String gtin;
        private Long productId;
        private String productName;
        private List<BatchDto> batches;

        public Builder gtin(String gtin) {
            this.gtin = gtin;
            return this;
        }

        public Builder productId(Long productId) {
            this.productId = productId;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder batches(List<BatchDto> batches) {
            this.batches = batches;
            return this;
        }

        public GtinDto build() {
            return new GtinDto(gtin, productId, productName, batches);
        }
    }
}
