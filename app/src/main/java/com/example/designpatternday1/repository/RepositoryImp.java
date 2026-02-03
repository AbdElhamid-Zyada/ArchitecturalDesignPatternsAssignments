package com.example.designpatternday1.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.datasource.local.ProductsLocalDataSource;
import com.example.designpatternday1.datasource.remote.ProductNetworkResponse;
import com.example.designpatternday1.datasource.remote.ProductsRemoteDataSource;
import com.example.designpatternday1.model.Product;

import java.util.List;

public class RepositoryImp implements RepositoryInterface {
    private ProductsLocalDataSource localDataSource;
    private ProductsRemoteDataSource remoteDataSource;
    private static RepositoryImp instance = null;

    private RepositoryImp(ProductsLocalDataSource local, ProductsRemoteDataSource remote) {
        this.localDataSource = local;
        this.remoteDataSource = remote;
    }

    public static synchronized RepositoryImp getInstance(ProductsLocalDataSource local,
            ProductsRemoteDataSource remote) {
        if (instance == null) {
            instance = new RepositoryImp(local, remote);
        }
        return instance;
    }

    @Override
    public void getProductsFromApi(ProductNetworkResponse networkDelegate) {
        remoteDataSource.getProductsFromNetwork(networkDelegate);
    }

    @Override
    public LiveData<List<Product>> getStoredProducts() {
        return localDataSource.getStoredProducts();
    }

    @Override
    public void insertProduct(Product product) {
        localDataSource.insertProduct(product);
    }

    @Override
    public void deleteProduct(Product product) {
        localDataSource.deleteProduct(product);
    }
}
