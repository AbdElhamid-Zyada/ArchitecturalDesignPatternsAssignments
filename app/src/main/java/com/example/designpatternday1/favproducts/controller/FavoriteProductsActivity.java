package com.example.designpatternday1.favproducts.controller;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.designpatternday1.R;
import com.example.designpatternday1.favproducts.view.FavoriteAdapter;
import com.example.designpatternday1.favproducts.view.OnFavoriteClickListener;
import com.example.designpatternday1.datasource.ProductLocalDataSourceImpl;
import com.example.designpatternday1.datasource.ProductRemoteDataSourceImpl;
import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.model.Repository;

import java.util.ArrayList;

public class FavoriteProductsActivity extends AppCompatActivity implements OnFavoriteClickListener {

    private RecyclerView recyclerView;
    private FavoriteAdapter adapter;
    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_products);

        recyclerView = findViewById(R.id.recyclerViewFav);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FavoriteAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        repository = Repository.getInstance(
                ProductRemoteDataSourceImpl.getInstance(),
                ProductLocalDataSourceImpl.getInstance(this));
        repository.getStoredProducts().observe(this, products -> {
            if (products != null) {
                adapter.setProducts(products);
            }
        });
    }

    @Override
    public void onFavoriteClick(Product product) {
        repository.deleteProduct(product);
        Toast.makeText(this, product.getTitle() + " removed from favorites", Toast.LENGTH_SHORT).show();
    }
}
