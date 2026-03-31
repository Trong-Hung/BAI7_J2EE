package com.example.BAI_22.model;

public class CartItem {
    private int productId;
    private String name;
    private long price;
    private int quantity;

    public long getSubTotal() {
        return price * quantity;
    }

    // --- TỰ VIẾT GETTER / SETTER ---
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}