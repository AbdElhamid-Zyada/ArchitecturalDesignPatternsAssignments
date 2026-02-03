package com.example.designpatternday1.datasource;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.example.designpatternday1.db.AppDatabase;
import com.example.designpatternday1.db.ProductDAO;
import com.example.designpatternday1.model.Product;
import java.util.List;

public class ProductLocalDataSourceImpl implements ProductLocalDataSource {

    private static ProductLocalDataSourceImpl instance = null;
    private ProductDAO productDAO;

    private ProductLocalDataSourceImpl(Context context) {
        productDAO = AppDatabase.getInstance(context).productDAO();
    }

    public static synchronized ProductLocalDataSourceImpl getInstance(Context context) {
        if (instance == null) {
            instance = new ProductLocalDataSourceImpl(context);
        }
        return instance;
    }

    @Override
    public LiveData<List<Product>> getStoredProducts() {
        return productDAO.getAllProducts();
    }

    @Override
    public void insertProduct(Product product) {
        new Thread(() -> productDAO.insertProduct(product)).start();
    }

    @Override
    public void deleteProduct(Product product) {
        new Thread(() -> productDAO.deleteProduct(product)).start();
    }
}
