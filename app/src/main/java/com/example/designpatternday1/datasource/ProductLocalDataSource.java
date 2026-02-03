package com.example.designpatternday1.datasource;

import androidx.lifecycle.LiveData;
import com.example.designpatternday1.model.Product;
import java.util.List;

public interface ProductLocalDataSource {
    LiveData<List<Product>> getStoredProducts();

    void insertProduct(Product product);

    void deleteProduct(Product product);
}
