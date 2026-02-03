package com.example.designpatternday1.allproducts.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.designpatternday1.R;
import com.example.designpatternday1.allproducts.presenter.AllProductsPresenter;
import com.example.designpatternday1.allproducts.presenter.PresenterInterface;
import com.example.designpatternday1.datasource.local.ProductsLocalDataSource;
import com.example.designpatternday1.datasource.remote.ProductsRemoteDataSource;
import com.example.designpatternday1.model.Product;
import com.example.designpatternday1.repository.RepositoryImp;

import java.util.ArrayList;
import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements ViewInterface, OnProductClicked {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private PresenterInterface presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_products);

        recyclerView = findViewById(R.id.recyclerViewAll);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        presenter = new AllProductsPresenter(this,
                RepositoryImp.getInstance(
                        ProductsLocalDataSource.getInstance(this),
                        ProductsRemoteDataSource.getInstance()));
        presenter.getProducts();
    }

    @Override
    public void showProducts(List<Product> products) {
        adapter.setProducts(products);
    }

    @Override
    public void showError(String error) {
        Toast.makeText(this, "Error: " + error, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onProductClick(Product product) {
        presenter.addToFavorite(product);
        Toast.makeText(this, product.getTitle() + " added to favorites", Toast.LENGTH_SHORT).show();
    }
}
