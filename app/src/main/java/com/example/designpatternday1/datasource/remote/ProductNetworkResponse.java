package com.example.designpatternday1.datasource.remote;

import com.example.designpatternday1.model.Product;

import java.util.List;

public interface ProductNetworkResponse {
    void onSuccessResponse(List<Product> products);

    void onFailureResponse(String errorMsg);
}
