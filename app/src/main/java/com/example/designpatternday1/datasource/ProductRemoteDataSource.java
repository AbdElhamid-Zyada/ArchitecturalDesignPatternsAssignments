package com.example.designpatternday1.datasource;

import com.example.designpatternday1.network.NetworkDelegate;

public interface ProductRemoteDataSource {
    void getProductsFromApi(NetworkDelegate networkDelegate);
}
