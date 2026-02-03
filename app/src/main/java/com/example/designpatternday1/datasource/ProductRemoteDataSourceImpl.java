package com.example.designpatternday1.datasource;

import com.example.designpatternday1.network.NetworkDelegate;
import com.example.designpatternday1.network.ProductClient;

public class ProductRemoteDataSourceImpl implements ProductRemoteDataSource {

    private static ProductRemoteDataSourceImpl instance = null;
    private ProductClient productClient;

    private ProductRemoteDataSourceImpl() {
        productClient = ProductClient.getInstance();
    }

    public static synchronized ProductRemoteDataSourceImpl getInstance() {
        if (instance == null) {
            instance = new ProductRemoteDataSourceImpl();
        }
        return instance;
    }

    @Override
    public void getProductsFromApi(NetworkDelegate networkDelegate) {
        productClient.makeApiCall(networkDelegate);
    }
}
