package com.example.designpatternday1.datasource.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.db.AppDatabase;
import com.example.designpatternday1.model.Product;

import java.util.List;

public class ProductsLocalDataSource {
    private static ProductsLocalDataSource instance = null;
    private ProductsDAO productsDAO;

    private ProductsLocalDataSource(Context context) {
        productsDAO = AppDatabase.getInstance(context).productDAO();
    }

    public static synchronized ProductsLocalDataSource getInstance(Context context) {
        if (instance == null) {
            instance = new ProductsLocalDataSource(context);
        }
        return instance;
    }

    public LiveData<List<Product>> getStoredProducts() {
        return productsDAO.getAllProducts();
    }

    public void insertProduct(Product product) {
        new Thread(() -> productsDAO.insertProduct(product)).start();
    }

    public void deleteProduct(Product product) {
        new Thread(() -> productsDAO.deleteProduct(product)).start();
    }
}
