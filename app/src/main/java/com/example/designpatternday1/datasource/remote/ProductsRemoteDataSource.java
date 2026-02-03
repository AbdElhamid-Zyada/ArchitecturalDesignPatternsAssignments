package com.example.designpatternday1.datasource.remote;

import com.example.designpatternday1.model.ProductResponse;
import com.example.designpatternday1.network.Network;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductsRemoteDataSource {
    private static ProductsRemoteDataSource instance = null;
    private Network network;

    private ProductsRemoteDataSource() {
        network = Network.getInstance();
    }

    public static synchronized ProductsRemoteDataSource getInstance() {
        if (instance == null) {
            instance = new ProductsRemoteDataSource();
        }
        return instance;
    }

    public void getProductsFromNetwork(ProductNetworkResponse response) {
        network.makeApiCall(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response1) {
                if (response1.isSuccessful() && response1.body() != null) {
                    response.onSuccessResponse(response1.body().getProducts());
                } else {
                    response.onFailureResponse("Error: " + response1.code());
                }
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                response.onFailureResponse(t.getMessage());
            }
        });
    }
}
