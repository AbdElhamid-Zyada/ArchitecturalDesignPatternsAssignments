package com.example.designpatternday1.model;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.db.AppDatabase;
import com.example.designpatternday1.db.ProductDAO;
import com.example.designpatternday1.network.NetworkDelegate;
import com.example.designpatternday1.network.ProductClient;

import java.util.List;

public class Repository {
    private Context context;
    private ProductDAO productDAO;
    private ProductClient productClient;
    private static Repository instance = null;

    private Repository(Context context) {
        this.context = context;
        productDAO = AppDatabase.getInstance(context).productDAO();
        productClient = ProductClient.getInstance();
    }

    public static synchronized Repository getInstance(Context context) {
        if (instance == null) {
            instance = new Repository(context);
        }
        return instance;
    }

    // Network calls
    public void getProductsFromApi(NetworkDelegate networkDelegate) {
        productClient.makeApiCall(networkDelegate);
    }

    // Database calls
    public LiveData<List<Product>> getStoredProducts() {
        return productDAO.getAllProducts();
    }

    public void insertProduct(Product product) {
        new Thread(() -> productDAO.insertProduct(product)).start();
    }

    public void deleteProduct(Product product) {
        new Thread(() -> productDAO.deleteProduct(product)).start();
    }
}
