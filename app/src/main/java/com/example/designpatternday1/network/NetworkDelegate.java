package com.example.designpatternday1.network;

import com.example.designpatternday1.model.Product;

import java.util.List;

public interface NetworkDelegate {
    void onSuccessResponse(List<Product> products);

    void onFailureResponse(String errorMsg);
}
