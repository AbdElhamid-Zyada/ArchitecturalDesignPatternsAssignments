package com.example.designpatternday1.allproducts.presenter;

import com.example.designpatternday1.allproducts.view.ViewInterface;
import com.example.designpatternday1.datasource.remote.ProductNetworkResponse;
import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.repository.RepositoryInterface;

import java.util.List;

public class AllProductsPresenter implements PresenterInterface, ProductNetworkResponse {
    private ViewInterface view;
    private RepositoryInterface repository;

    public AllProductsPresenter(ViewInterface view, RepositoryInterface repository) {
        this.view = view;
        this.repository = repository;
    }

    @Override
    public void getProducts() {
        repository.getProductsFromApi(this);
    }

    @Override
    public void addToFavorite(Product product) {
        repository.insertProduct(product);
    }

    @Override
    public void onSuccessResponse(List<Product> products) {
        view.showProducts(products);
    }

    @Override
    public void onFailureResponse(String errorMsg) {
        view.showError(errorMsg);
    }
}
