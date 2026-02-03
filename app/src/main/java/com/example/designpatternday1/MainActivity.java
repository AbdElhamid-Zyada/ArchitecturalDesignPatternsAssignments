package com.example.designpatternday1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.designpatternday1.allproducts.controller.AllProductsActivity;
import com.example.designpatternday1.favproducts.controller.FavoriteProductsActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAll = findViewById(R.id.btnAllProducts);
        Button btnFav = findViewById(R.id.btnFavProducts);
        Button btnExit = findViewById(R.id.btnExit);

        btnAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AllProductsActivity.class);
            startActivity(intent);
        });

        btnFav.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoriteProductsActivity.class);
            startActivity(intent);
        });

        btnExit.setOnClickListener(v -> finish());
    }
}