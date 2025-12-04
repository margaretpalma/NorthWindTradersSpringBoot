package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.models.Product;

import java.util.List;

//shape of things
//shape of productDAO
public interface ProductDao {

    int add(Product product);
    List<Product> getAll();



}
