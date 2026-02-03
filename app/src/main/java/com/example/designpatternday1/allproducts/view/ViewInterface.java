package com.example.designpatternday1.allproducts.view;

import com.example.designpatternday1.model.Product;

import java.util.List;

public interface ViewInterface {
    void showProducts(List<Product> products);

    void showError(String error);
}
