package com.example.designpatternday1.allproducts.presenter;

import com.example.designpatternday1.model.Product;

public interface PresenterInterface {
    void getProducts();

    void addToFavorite(Product product);
}
