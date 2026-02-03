package com.example.designpatternday1.favproducts.presenter;

import androidx.lifecycle.LiveData;

import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.repository.RepositoryInterface;

import java.util.List;

public class FavMoviePresenter implements PresenterInterface {
    private RepositoryInterface repository;

    public FavMoviePresenter(RepositoryInterface repository) {
        this.repository = repository;
    }

    @Override
    public LiveData<List<Product>> getStoredProducts() {
        return repository.getStoredProducts();
    }

    @Override
    public void removeFromFavorite(Product product) {
        repository.deleteProduct(product);
    }
}
