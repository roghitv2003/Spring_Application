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

    public void updateProduct(Product prod) {
        int index=0;
        for(int i=0;i< products.size();i++){
            if (products.get(i).getProId() == prod.getProId())
                index=i;
        }

        products.set(index,prod);
    }

    public void deleteProduct(int proId){
        int index=0;
        for(int i=0;i< products.size();i++){
            if (products.get(i).getProId() == proId)
                index=i;
        }
        products.remove(index);
    }
}
