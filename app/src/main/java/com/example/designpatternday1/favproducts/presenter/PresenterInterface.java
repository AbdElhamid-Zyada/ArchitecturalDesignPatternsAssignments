package com.example.designpatternday1.favproducts.presenter;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.model.Product;

import java.util.List;

public interface PresenterInterface {
    LiveData<List<Product>> getStoredProducts();

    void removeFromFavorite(Product product);
}
