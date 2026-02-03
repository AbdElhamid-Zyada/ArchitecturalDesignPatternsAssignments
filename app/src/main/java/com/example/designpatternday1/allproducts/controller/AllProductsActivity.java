package com.example.designpatternday1.allproducts.controller;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.designpatternday1.R;
import com.example.designpatternday1.allproducts.view.OnProductClickListener;
import com.example.designpatternday1.allproducts.view.ProductAdapter;
import com.example.designpatternday1.datasource.ProductLocalDataSourceImpl;
import com.example.designpatternday1.datasource.ProductRemoteDataSourceImpl;
import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.model.Repository;
import com.example.designpatternday1.network.NetworkDelegate;

import java.util.ArrayList;
import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements NetworkDelegate, OnProductClickListener {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private Repository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_products);

        recyclerView = findViewById(R.id.recyclerViewAll);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        repository = Repository.getInstance(
                ProductRemoteDataSourceImpl.getInstance(),
                ProductLocalDataSourceImpl.getInstance(this));
        repository.getProductsFromApi(this);
    }

    @Override
    public void onSuccessResponse(List<Product> products) {
        adapter.setProducts(products);
    }

    @Override
    public void onFailureResponse(String errorMsg) {
        Toast.makeText(this, "Error: " + errorMsg, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onProductClick(Product product) {
        repository.insertProduct(product);
        Toast.makeText(this, product.getTitle() + " added to favorites", Toast.LENGTH_SHORT).show();
    }
}
