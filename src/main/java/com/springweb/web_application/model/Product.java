package com.springweb.web_application.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Component
@Entity
public class Product
{
    @Id
    private int proId;
    private String proName;
    private int price;

    public Product() {

    }
    public Product(int proId, String proName, int price) {
        this.proName = proName;
        this.proId = proId;
        this.price = price;
    }




    public void setProId(int proId) {
        this.proId = proId;
    }

    public int getProId() {
        return this.proId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "proId=" + proId +
                ", proName='" + proName + '\'' +
                ", price=" + price +
                '}';
    }
}
