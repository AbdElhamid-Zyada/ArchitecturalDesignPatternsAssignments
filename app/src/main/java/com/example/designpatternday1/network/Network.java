package com.example.designpatternday1.network;

import com.example.designpatternday1.model.ProductResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Network {
    private static final String BASE_URL = "https://dummyjson.com/";
    private static Network instance = null;
    private ProductsServices productsServices;

    private Network() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        productsServices = retrofit.create(ProductsServices.class);
    }

    public static synchronized Network getInstance() {
        if (instance == null) {
            instance = new Network();
        }
        return instance;
    }

    public void makeApiCall(Callback<ProductResponse> callback) {
        Call<ProductResponse> call = productsServices.getProducts();
        call.enqueue(callback);
    }
}
