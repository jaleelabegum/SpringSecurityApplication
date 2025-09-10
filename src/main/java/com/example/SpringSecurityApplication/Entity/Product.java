package com.example.SpringSecurityApplication.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Product_Details")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer PId;
    private String ProductName;
    private Double Price;
    private Integer Quantity;

    public Integer getPId() {
        return PId;
    }

    public String getProductName() {
        return ProductName;
    }

    public Double getPrice() {
        return Price;
    }

    public Integer getQuantity() {
        return Quantity;
    }

    public void setPId(Integer PId) {
        this.PId = PId;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public void setPrice(Double price) {
        Price = price;
    }

    public void setQuantity(Integer quantity) {
        Quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "PId=" + PId +
                ", ProductName='" + ProductName + '\'' +
                ", Price=" + Price +
                ", Quantity=" + Quantity +
                '}';
    }
}
