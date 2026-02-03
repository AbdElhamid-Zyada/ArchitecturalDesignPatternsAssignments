package com.example.designpatternday1.favproducts.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.designpatternday1.R;
import com.example.designpatternday1.datasource.local.ProductsLocalDataSource;
import com.example.designpatternday1.datasource.remote.ProductsRemoteDataSource;
import com.example.designpatternday1.favproducts.presenter.FavMoviePresenter;
import com.example.designpatternday1.favproducts.presenter.PresenterInterface;
import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.repository.RepositoryImp;

import java.util.ArrayList;

public class FavMoviesActivity extends AppCompatActivity implements ViewInterface, OnFavoriteClickListener {

    private RecyclerView recyclerView;
    private FavMoviesAdapter adapter;
    private PresenterInterface presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_products);

        recyclerView = findViewById(R.id.recyclerViewFav);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FavMoviesAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        presenter = new FavMoviePresenter(
                RepositoryImp.getInstance(
                        ProductsLocalDataSource.getInstance(this),
                        ProductsRemoteDataSource.getInstance()));

        presenter.getStoredProducts().observe(this, products -> {
            if (products != null) {
                showProducts(products);
            }
        });
    }

    @Override
    public void showProducts(java.util.List<Product> products) {
        adapter.setProducts(products);
    }

    @Override
    public void onFavoriteClick(Product product) {
        presenter.removeFromFavorite(product);
        Toast.makeText(this, product.getTitle() + " removed from favorites", Toast.LENGTH_SHORT).show();
    }
}
