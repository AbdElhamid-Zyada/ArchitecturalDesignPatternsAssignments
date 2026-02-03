package com.example.designpatternday1.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.designpatternday1.datasource.local.ProductsDAO;
import com.example.designpatternday1.model.Product;

@Database(entities = { Product.class }, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance = null;

    public abstract ProductsDAO productDAO();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class, "products_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
