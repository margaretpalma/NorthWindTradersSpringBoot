package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.models.Product;

import java.util.ArrayList;
import java.util.List;

public class SimpleProductDao implements ProductDao {


public SimpleProductDao(){
    add(new Product(1, "Apple", "Fruit", 1.99f));
    add(new Product(2, "Blueberry", "Fruit", 2.99f));
}

//Store products

List<Product> products = new ArrayList<>();


int counter = 1;

//right click, implement, NEED if you're going to be a product DAO
//example of not using a hashtable
    @Override
    public int add(Product product) {
        product.setProductId(counter++);
        products.add(product);
        return product.getProductId();
    }

    //return the list of products
    @Override
    public List<Product> getAll() {
        return products;
    }
}
