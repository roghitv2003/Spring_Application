package com.springweb.web_application.service;

import com.springweb.web_application.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService
{
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101,"Mi NoteBooke",45000),
            new Product(102,"Sumsung Tab A7",34000)));

    public List<Product> getProducts()
    {
        return products;
    }

    public Product getProductById(int proId) {
        return products.stream()
                .filter(p -> p.getProId() == proId)
                .findFirst().orElse(new Product(100,"NO ITEAMS",0));
    }
    public void addProduct(Product prod){
        products.add(prod);
    }
}
