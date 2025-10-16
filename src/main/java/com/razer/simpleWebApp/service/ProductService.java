package com.razer.simpleWebApp.service;

import com.razer.simpleWebApp.model.Product;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Service
public class ProductService {

    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101,"Iphone",50000),
            new Product(102,"Macbook",150000),
            new Product(103,"GPU",80000)
    ));

    public Product getProductId(int prodId) {
        return products.stream()
                .filter(p -> p.getProdId() == prodId)
                .findFirst().orElse(new Product(000,"no item",0));
    }

    public void addProduct(Product prod) {
        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index = 0;
        for(int i=0;i<products.size();i++){
            if(products.get(i).getProdId() == prod.getProdId()){
                index=i;
            }
        }
        products.set(index,prod);
    }

    public void deleteProduct(int prodId) {
        int index = -1;
        for(int i=0;i<products.size();i++){
            if(products.get(i).getProdId() == prodId){
                index=i;
            }
        }
        if(index==-1){
            System.out.println("Product not found");
        }
        else{
            System.out.println("Removing product "+prodId);
            products.remove(index);
        }
    }

}
