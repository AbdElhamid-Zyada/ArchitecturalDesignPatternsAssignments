package com.example.designpatternday1.repository;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.datasource.remote.ProductNetworkResponse;
import com.example.designpatternday1.model.Product;

import java.util.List;

public interface RepositoryInterface {
    void getProductsFromApi(ProductNetworkResponse networkDelegate);

    LiveData<List<Product>> getStoredProducts();

    void insertProduct(Product product);

    void deleteProduct(Product product);
}
