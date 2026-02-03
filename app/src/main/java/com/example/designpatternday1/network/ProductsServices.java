package com.example.designpatternday1.network;

import com.example.designpatternday1.model.ProductResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductsServices {
    @GET("products")
    Call<ProductResponse> getProducts();
}
