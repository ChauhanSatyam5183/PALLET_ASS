package com.example.PALLET.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "gtins")
@Builder
public class Gtin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gtin_id")
    private Long id;

    @Column(name = "gtin_code", nullable = false, unique = true, length = 20)
    private String gtin;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @OneToMany(mappedBy = "gtin", cascade = CascadeType.ALL)
    private List<Batch> batches;

    public Gtin() {}

    public Gtin(Long id, String gtin, Product product, List<Batch> batches) {
        this.id = id;
        this.gtin = gtin;
        this.product = product;
        this.batches = batches;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGtin() { return gtin; }
    public void setGtin(String gtin) { this.gtin = gtin; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public List<Batch> getBatches() { return batches; }
    public void setBatches(List<Batch> batches) { this.batches = batches; }


    public static class Builder {
        private String gtin;
        private Product product;

        public Builder gtin(String gtin) {
            this.gtin = gtin;
            return this;
        }

        public Builder product(Product product) {
            this.product = product;
            return this;
        }

        public Gtin build() {
            Gtin g = new Gtin();
            g.setGtin(this.gtin);
            g.setProduct(this.product);
            return g;
        }
    }
}
