package com.example.designpatternday1.network;

import com.example.designpatternday1.model.ProductResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ProductClient {
    private static final String BASE_URL = "https://dummyjson.com/";
    private static ProductClient instance = null;
    private ProductService productService;

    private ProductClient() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        productService = retrofit.create(ProductService.class);
    }

    public static synchronized ProductClient getInstance() {
        if (instance == null) {
            instance = new ProductClient();
        }
        return instance;
    }

    public void makeApiCall(NetworkDelegate networkDelegate) {
        Call<ProductResponse> call = productService.getProducts();
        call.enqueue(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    networkDelegate.onSuccessResponse(response.body().getProducts());
                } else {
                    networkDelegate.onFailureResponse("Error: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                networkDelegate.onFailureResponse(t.getMessage());
            }
        });
    }
}
