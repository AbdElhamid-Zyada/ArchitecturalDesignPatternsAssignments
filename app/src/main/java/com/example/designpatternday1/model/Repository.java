package com.example.designpatternday1.model;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.example.designpatternday1.datasource.ProductLocalDataSource;
import com.example.designpatternday1.datasource.ProductLocalDataSourceImpl;
import com.example.designpatternday1.datasource.ProductRemoteDataSource;
import com.example.designpatternday1.datasource.ProductRemoteDataSourceImpl;
import com.example.designpatternday1.network.NetworkDelegate;
import java.util.List;

public class Repository {
    private ProductLocalDataSource localDataSource;
    private ProductRemoteDataSource remoteDataSource;
    private static Repository instance = null;

    private Repository(ProductRemoteDataSource remoteDataSource, ProductLocalDataSource localDataSource) {
        this.remoteDataSource = remoteDataSource;
        this.localDataSource = localDataSource;
    }

    public static synchronized Repository getInstance(ProductRemoteDataSource remoteDataSource,
            ProductLocalDataSource localDataSource) {
        if (instance == null) {
            instance = new Repository(remoteDataSource, localDataSource);
        }
        return instance;
    }

    public void getProductsFromApi(NetworkDelegate networkDelegate) {
        remoteDataSource.getProductsFromApi(networkDelegate);
    }

    public LiveData<List<Product>> getStoredProducts() {
        return localDataSource.getStoredProducts();
    }

    public void insertProduct(Product product) {
        localDataSource.insertProduct(product);
    }

    public void deleteProduct(Product product) {
        localDataSource.deleteProduct(product);
    }
}
