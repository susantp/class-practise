package com.techbizz.westminster.classpractise.demo.productapi;

public class DirtyDigitalProduct {
    private int id;
    private String name;
    private int qty;
    private boolean inStock;
    private Double unitPrice;
    private String downloadUrl;
    private Double fileSizeMB;

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getQty() {
        return this.qty;
    }

    public boolean isInStock() {
        return this.inStock;
    }

    public Double getUnitPrice() {
        return this.unitPrice;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public Double getFileSizeMB() {
        return this.fileSizeMB;
    }
}
